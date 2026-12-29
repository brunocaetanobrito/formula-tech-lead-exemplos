# Análise de gap

## Já existe

- Fila `separar-pedido` e contrato `SepararPedido.v1` (`catalogo/sistema.md`).
- Eventos `PedidoSeparado.v1` e `SeparacaoRecusada.v1` (`catalogo/contratos/`).

## Falta

- casa-web: opção de retirada e telas de "separando", "atrasado", "pronto" e "não foi possível".
- casa-pedidos-api: estados de retirada e consumo dos eventos da loja.
- casa-loja-worker: prazo de guarda diferente para retirada.
- casa-notificador: mensagens de pronto e de recusa.

## Dependências

- Time Relacionamento: a RN-14 limita a 2 mensagens por pedido no dia. O pedido original não cita esse time.
- Time Plataforma: alerta para a fila de mensagens mortas de `separar-pedido`.

## Contradições

| Regra | Conflita com | Por quê |
|---|---|---|
| RN-03 | Pedido (2 horas) | O site pode mostrar um saldo de até 4 horas atrás e vender o que a loja não tem mais. |
| RN-07 | Pedido (2 horas) | O item volta para a prateleira em 1 hora. O cliente que confia no prazo de 2 horas pode chegar e não encontrar. |
| RN-11 | "Todos os produtos" | Sob medida leva 1 dia útil. |

## Perguntas

- [x] P-01 (negócio): com o saldo do site atrasado, o pedido é confirmado na compra ou só depois que a loja separa? Confirmar na compra vende sem ter; confirmar depois exige um estado "separando".
  - Resposta: só depois que a loja separa. O site mostra "separando". (Larissa, PO, 2026-12-22)
- [x] P-02 (Time Lojas): por quanto tempo guardar o pedido de retirada? 1 hora mantém a RN-07 e frustra o cliente; até fechar ocupa o balcão.
  - Resposta: até a loja fechar, só para retirada. A RN-07 continua valendo para o resto. (Time Lojas, 2026-12-22)
- [x] P-03 (negócio): produto sob medida entra na promessa de 2 horas?
  - Resposta: não entra. Mostrar o prazo de 1 dia útil. (Larissa, PO, 2026-12-22)
- [x] P-04 (negócio, aberta pela resposta da P-02): o pedido fica guardado só até a loja fechar. E quem compra perto do fechamento? Com a loja fechando às 18h, a compra das 16h pode ficar pronta às 18h, sem tempo para retirar. Esconder a opção perde venda; guardar para o dia seguinte ocupa o balcão à noite.
  - Resposta: esconder a opção quando faltarem menos de 3 horas para fechar. Assim sobra pelo menos 1 hora para retirar. (Larissa, PO, 2026-12-22)
- [x] P-05 (negócio, aberta na revisão da arquitetura): o que o cliente vê se a loja não responder em 2 horas? Cancelar sozinho perde a venda; não mostrar nada deixa o cliente sem saber.
  - Resposta: mostrar "Atrasado" no acompanhamento e alertar a loja. O pedido continua valendo, e o cliente recebe o aviso de pronto ou de recusa quando a loja responder. (Larissa, PO, 2026-12-22)
