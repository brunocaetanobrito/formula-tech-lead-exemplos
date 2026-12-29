# História

**Como** cliente da Casa Tijolo
**Quero** comprar no site e retirar na loja no mesmo dia
**Para** não esperar a entrega

## Critérios de aceite

### CA-01: pedido confirmado pela loja
- Dado um pedido para retirada com itens de prateleira
- Quando a loja separa todos os itens
- Então o pedido muda para "Pronto para retirada" em até 2 horas depois da compra, dentro do horário da loja

### CA-02: loja sem o item
- Dado um pedido para retirada
- Quando a loja não encontra um dos itens
- Então o pedido muda para "Não foi possível separar" e o cliente é avisado

### CA-03: produto sob medida
- Dado um produto sob medida no carrinho
- Quando o cliente escolhe retirar na loja
- Então o site não oferece a opção de 2 horas e mostra o prazo de 1 dia útil

### CA-04: pedido guardado até o fim do dia
- Dado um pedido pronto para retirada
- Quando passa 1 hora sem o cliente aparecer
- Então o pedido continua guardado até a loja fechar

### CA-05: um aviso só
- Dado um pedido que ficou pronto
- Quando a mesma mensagem chega duas vezes ao sistema
- Então o cliente recebe um aviso só

### CA-06: perto do fechamento
- Dado que faltam menos de 3 horas para a loja fechar
- Quando o cliente escolhe retirar na loja
- Então a opção de 2 horas não é oferecida

### CA-07: prazo vencido
- Dado um pedido em "separando"
- Quando passam 2 horas da compra sem resposta da loja
- Então o acompanhamento mostra "Atrasado", a loja recebe um alerta e o pedido continua valendo

## Como vamos medir

- Pedidos prontos em até 2 horas: intervalo entre a compra e o evento `PedidoSeparado`.
- Pedidos recusados por falta de item: quantidade de `SeparacaoRecusada` com o motivo `SEM_ESTOQUE`.

## Suposições

- A loja tem alguém para separar pedidos durante todo o horário de funcionamento.

## Fora do escopo

- Troca de loja depois da compra.
- Retirada por outra pessoa.

## Termos sem definição

- Nenhum. "Pronto para retirada" e "sob medida" estão no glossário.
