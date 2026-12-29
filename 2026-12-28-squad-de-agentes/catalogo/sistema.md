# Sistema da Casa Tijolo (empresa fictícia)

## Repositórios

| Repositório | O que faz | Tecnologia | Dono |
|---|---|---|---|
| casa-web | Loja virtual | React | Time Loja |
| casa-pedidos-api | Recebe e acompanha pedidos | Java 21, Spring Boot, Azure SQL | Time Pedidos |
| casa-loja-worker | Separa o pedido na loja física | Java 21, Azure SQL | Time Lojas |
| casa-notificador | Avisa o cliente | Java 21 | Time Relacionamento |
| casa-infra | Infraestrutura como código | Bicep | Time Plataforma |

## Como eles conversam

| De | Para | Como | Contrato |
|---|---|---|---|
| casa-web | casa-pedidos-api | HTTP | API de pedidos |
| casa-pedidos-api | casa-loja-worker | Fila `separar-pedido` (Azure Service Bus) | SepararPedido.v1 |
| casa-loja-worker | casa-pedidos-api, casa-notificador | Tópico `pedidos-eventos` (Event Hubs, protocolo Kafka) | PedidoSeparado.v1, SeparacaoRecusada.v1 |

## Onde roda no Azure

| O quê | Serviço |
|---|---|
| casa-web | Azure Static Web Apps |
| casa-pedidos-api, casa-loja-worker, casa-notificador | Azure Container Apps |
| Bancos | Azure SQL Database, um por serviço |
| Acesso entre os serviços | Identidade gerenciada, sem senha em arquivo |
| Rastreamento e alertas | Application Insights e Azure Monitor |

A fila usa o Service Bus na camada Standard, por causa da detecção de duplicadas. O tópico usa o Event Hubs na camada Standard, porque a Basic não aceita Kafka.

## Como testar cada repositório

| Repositório | Comando |
|---|---|
| casa-web | `npm test` |
| casa-pedidos-api, casa-loja-worker, casa-notificador | `./mvnw test` |
| casa-infra | `az bicep build --file main.bicep` |

## Fatos que mudam decisão

- O site lê uma cópia do estoque. Quem sabe o saldo real da loja é o `casa-loja-worker`.
- O horário de funcionamento está no cadastro de lojas do `casa-pedidos-api`. O `casa-loja-worker` conhece o horário da própria loja.
