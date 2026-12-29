# 0001: comando na fila, evento no tópico

- Status: aceita
- Data: 2026-12-22 (fictícia)
- Quem decidiu: Renata, Tech Lead (personagem)
- Confiança: alta

## Contexto

Os serviços da Casa Tijolo precisam pedir ações uns aos outros e também contar o que aconteceu. Usar o mesmo canal para tudo misturava as duas coisas, e ninguém sabia quem era o dono de cada mensagem.

## Opções

1. Tudo no Service Bus, com fila e tópico.
2. Tudo no Event Hubs, pelo protocolo Kafka.
3. Comando na fila do Service Bus e evento no Event Hubs.

## Decisão

Opção 3. O comando tem um dono e aproveita a fila de mensagens mortas e a detecção de duplicadas. O evento tem vários leitores, e alguns precisam reler o histórico.

## O que a gente aceita perder

- São dois serviços para pagar, monitorar e ensinar.

## Quando rever

- Se nenhum consumidor reler o histórico por seis meses, a opção 1 resolve com uma peça a menos.

Origem: AD-02 da [DEM-001](../../demandas/DEM-001-retirada-em-2-horas/03-arquitetura.md).
