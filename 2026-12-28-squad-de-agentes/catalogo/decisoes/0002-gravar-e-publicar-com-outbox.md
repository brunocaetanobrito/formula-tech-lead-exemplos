# 0002: gravar e publicar com outbox

- Status: aceita
- Data: 2026-12-22 (fictícia)
- Quem decidiu: Renata, Tech Lead (personagem)
- Confiança: alta

## Contexto

Um serviço grava no banco e avisa os outros por mensagem. O banco e a mensageria não participam da mesma transação. Uma queda entre os dois passos deixa o pedido sem comando.

## Opções

1. Gravar no banco e publicar em seguida.
2. Gravar o dado e a mensagem na mesma transação, em uma tabela `outbox`, e publicar depois.

## Decisão

Opção 2, em todo serviço que grava e publica.

## O que a gente aceita perder

- A mensagem sai com um pequeno atraso.
- Existe mais uma tabela e um publicador para monitorar. A mesma mensagem pode sair duas vezes, por isso o PRI-04 existe.

## Quando rever

- Se a tabela virar gargalo ou se a plataforma oferecer publicação dentro da transação.

Origem: AD-03 da [DEM-001](../../demandas/DEM-001-retirada-em-2-horas/03-arquitetura.md).
