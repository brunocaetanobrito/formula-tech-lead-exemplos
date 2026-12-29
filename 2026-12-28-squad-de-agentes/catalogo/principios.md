# Princípios (fictícios)

Valem para toda demanda. O Arquiteto segue, o Revisor confere, e uma exceção precisa de decisão registrada em `decisoes/`.

## Produto

- PRI-01: todo critério de aceite tem teste.
- PRI-02: novidade nasce desligada e é ligada em uma loja primeiro.

## Técnica

- PRI-03: contrato publicado não muda de forma incompatível. Mudou, nasce a próxima versão.
- PRI-04: todo consumidor aguenta mensagem repetida.
- PRI-05: toda mudança de banco tem caminho de volta.
- PRI-06: a loja física continua funcionando se o site cair, e o contrário também.

## Segurança e dados

- PRI-07: serviço acessa serviço com identidade gerenciada. Segredo nunca entra em código, log ou documento.
- PRI-08: log guarda o número do pedido, nunca nome, telefone ou endereço do cliente.

## Critérios técnicos

- Pedir uma ação a um dono (comando): fila do Service Bus.
- Avisar o que já aconteceu a vários interessados que podem reler (evento): Event Hubs, pelo protocolo Kafka.
- Se um tópico do Service Bus resolver sozinho, prefira a solução com uma peça a menos.
