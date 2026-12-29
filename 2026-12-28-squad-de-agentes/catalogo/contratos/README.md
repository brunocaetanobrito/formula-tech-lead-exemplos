# Contratos de mensagem

Um arquivo por mensagem e por versão, em JSON Schema: `NomeDaMensagem.vN.json`. O nome de comando é um pedido (`SepararPedido`), e o de evento é algo que já aconteceu (`PedidoSeparado`).

- Campo novo e opcional: mesma versão.
- Campo removido, renomeado ou obrigatório: versão nova. As duas convivem até o último consumidor migrar.
- A solução não usa mensageria? Guarde aqui o contrato da API, ou apague a pasta.

| Contrato | Tipo | Quem envia | Quem recebe |
|---|---|---|---|
| SepararPedido.v1 | comando | casa-pedidos-api | casa-loja-worker |
| PedidoSeparado.v1 | evento | casa-loja-worker | casa-pedidos-api, casa-notificador |
| SeparacaoRecusada.v1 | evento | casa-loja-worker | casa-pedidos-api, casa-notificador |
