# Regras de negócio (fictícias)

O código de uma regra não muda e não é reaproveitado. A numeração tem saltos porque o exemplo mostra só as regras que esta demanda usa.

| Código | Regra | Por que existe | Onde é aplicada | Dono |
|---|---|---|---|---|
| RN-03 | O estoque mostrado no site é atualizado a partir das lojas a cada 4 horas. | Consultar cada loja a cada visita deixaria o site lento. | casa-web, casa-pedidos-api | Time Lojas |
| RN-07 | Item separado e não retirado volta para a prateleira depois de 1 hora. | O balcão é pequeno. | casa-loja-worker | Time Lojas |
| RN-11 | Produto cortado sob medida leva 1 dia útil para ficar pronto. | O corte tem fila própria. | casa-pedidos-api | Time Lojas |
| RN-14 | O cliente recebe no máximo 2 mensagens por pedido no mesmo dia. | Mensagem demais gera descadastro. | casa-notificador | Time Relacionamento |
