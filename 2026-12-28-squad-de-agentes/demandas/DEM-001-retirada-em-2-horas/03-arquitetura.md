# Arquitetura

## O que muda por repositório

- casa-infra: alertas para mensagem parada em `separar-pedido` e para a fila de mensagens mortas; chave `retirada-2h`.
- casa-loja-worker: calcula `guardadoAte` pelo horário da loja.
- casa-pedidos-api: grava pedido e comando na mesma transação; consome os eventos da loja; recusa a opção de 2 horas para sob medida e a menos de 3 horas do fechamento; mostra "atrasado" quando o prazo vence.
- casa-notificador: avisa pronto e recusa, uma vez por pedido.
- casa-web: opção de retirada e acompanhamento.

## Fluxo

1. casa-web envia o pedido por HTTP (síncrono) e recebe "separando".
2. casa-pedidos-api grava o pedido e o comando na tabela `outbox`, na mesma transação.
3. Um publicador lê a `outbox` e envia `SepararPedido` para a fila (comando).
4. casa-loja-worker confere o saldo real, separa e grava o evento na própria `outbox`.
5. O evento `PedidoSeparado` ou `SeparacaoRecusada` vai para o tópico `pedidos-eventos` (evento).
6. casa-pedidos-api atualiza o estado e casa-notificador avisa o cliente, cada um com seu grupo de consumidores.

## Contratos

- SepararPedido.v1
- PedidoSeparado.v1
- SeparacaoRecusada.v1

## Quando falha

- Mensagem duplicada: o consumidor grava o `eventId` na mesma transação do efeito. Chave repetida, mensagem ignorada.
- Aviso ao cliente: o envio sai do banco e não entra na transação. casa-notificador grava o `eventId` e o aviso pendente juntos, e um processo separado envia e marca como enviado, usando o `eventId` como chave de idempotência do canal (AD-04).
- Evento fora de ordem: `pedidoId` é a chave da partição, e o estado final não volta para "separando".
- Loja parada: a mensagem espera na fila e o alerta de mensagem parada avisa antes de o prazo de 2 horas vencer. Se vencer, casa-pedidos-api mostra "atrasado". Um `PedidoSeparado` ou `SeparacaoRecusada` que chegue depois ainda muda o estado.
- Comando inválido: vai para a fila de mensagens mortas do Service Bus, com alerta.
- Evento inválido: o Event Hubs não tem fila de mensagens mortas própria ([documentação](https://learn.microsoft.com/azure/well-architected/service-guides/azure-event-hubs#reliability)). O consumidor grava o conteúdo e o erro em uma tabela, gera alerta e segue, para não travar a partição. Uma pessoa corrige e reprocessa.

## Segurança e dados pessoais

- O comando e os eventos levam o número do pedido, sem nome, telefone ou endereço (PRI-08).
- casa-notificador busca o contato do cliente na hora do envio e não guarda em log.
- casa-pedidos-api só mostra o acompanhamento para o dono do pedido.

## Decisões

### AD-01: confirmar só depois da separação
- Decisão: a compra termina em "separando" e a loja confirma.
- Alternativa descartada: consultar o saldo da loja durante a compra.
- Motivo: a compra passaria a depender de a loja estar no ar (resposta P-01).

### AD-02: comando no Service Bus, evento no Event Hubs
- Decisão: `SepararPedido` na fila; o que aconteceu, no tópico com protocolo Kafka.
- Alternativa descartada: um tópico do Service Bus para tudo, com uma peça a menos.
- Motivo: o tópico `pedidos-eventos` já existe e outros consumidores releem o histórico.

### AD-03: caixa de saída (outbox)
- Decisão: gravar dado e mensagem na mesma transação e publicar depois.
- Alternativa descartada: salvar no banco e publicar em seguida.
- Motivo: uma queda entre os dois passos deixaria pedido sem comando.

### AD-04: na dúvida, repetir o aviso
- Decisão: enviar primeiro e marcar como enviado depois, sempre com a mesma chave de idempotência.
- Alternativa descartada: marcar antes de enviar. Uma queda no meio deixaria o cliente sem aviso.
- Limite: mensagem repetida na entrada não gera outro aviso. Se o canal não aceitar chave de idempotência, uma queda entre enviar e marcar ainda pode repetir.
