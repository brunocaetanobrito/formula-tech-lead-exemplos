# Plano

| Tarefa | Repositório | O que entrega | Atende | Depende de |
|---|---|---|---|---|
| T-01 | casa-infra | Alertas de mensagem parada e de mensagens mortas; chave `retirada-2h` desligada | CA-01, CA-02, CA-07 | - |
| T-02 | casa-loja-worker | Separação com guarda até fechar e consumo sem duplicar | CA-01, CA-02, CA-04 | T-01 |
| T-03 | casa-notificador | Aviso de pronto e de recusa, com chave de idempotência no envio | CA-02, CA-05 | T-01 |
| T-04 | casa-pedidos-api | Outbox, estados de retirada, validação da opção de 2 horas, prazo vencido e consumo dos eventos | CA-01, CA-02, CA-03, CA-06, CA-07 | T-02 |
| T-05 | casa-web | Opção de retirada, regras de quando ela aparece e acompanhamento | CA-01, CA-02, CA-03, CA-04, CA-06, CA-07 | T-03, T-04 |

## Como ligar e desligar

A chave `retirada-2h` nasce desligada. Ligar primeiro em uma loja. Desligar a chave esconde a opção no site, e os pedidos em andamento terminam normalmente.

## O que muda no catálogo

Entra por PR junto com a ativação da chave `retirada-2h`, com a revisão do dono de cada regra.

- RN-07 (alterada, Time Lojas): acrescentar "Pedido de retirada fica guardado até a loja fechar."
- RN-15 (nova, Time Lojas): a retirada em 2 horas não aparece para produto sob medida nem a menos de 3 horas do fechamento.
- RN-16 (nova, Time Lojas): retirada sem resposta da loja em 2 horas aparece como "Atrasado" e gera alerta. O pedido não é cancelado sozinho.
