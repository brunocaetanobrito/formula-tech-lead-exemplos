# Testes

| Teste | Cobre | Cenário | Tipo | Repositório |
|---|---|---|---|---|
| TS-01 | CA-01 | Todos os itens no saldo: publica PedidoSeparado | integração | casa-loja-worker |
| TS-02 | CA-01 | PedidoSeparado muda o estado para pronto | integração | casa-pedidos-api |
| TS-03 | CA-02 | Um item em falta: publica SeparacaoRecusada com SEM_ESTOQUE | integração | casa-loja-worker |
| TS-04 | CA-03 | Tinta misturada no carrinho: opção de 2 horas não aparece | unidade | casa-web |
| TS-05 | CA-04 | Loja fecha às 18h: guardadoAte é 18h do mesmo dia | unidade | casa-loja-worker |
| TS-06 | CA-05 | Mesmo eventId entregue duas vezes: um aviso só | integração | casa-notificador |
| TS-07 | CA-01 | PedidoSeparado atrasado não volta o estado de um pedido retirado | unidade | casa-pedidos-api |
| TS-08 | CA-01, CA-02 | Mensagens publicadas respeitam os três contratos | contrato | casa-loja-worker |
| TS-09 | CA-02 | Comando inválido vai para a fila de mensagens mortas | integração | casa-loja-worker |
| TS-10 | CA-03, CA-06 | Sob medida no carrinho, ou compra às 15h01 com a loja fechando às 18h: a API recusa a retirada em 2 horas | unidade | casa-pedidos-api |
| TS-11 | CA-07 | Passam 2 horas sem resposta da loja: o estado é "atrasado", e um PedidoSeparado depois disso muda para pronto | integração | casa-pedidos-api |
| TS-12 | CA-05 | O serviço cai depois de enviar e antes de marcar: o reenvio usa a mesma chave de idempotência | integração | casa-notificador |
