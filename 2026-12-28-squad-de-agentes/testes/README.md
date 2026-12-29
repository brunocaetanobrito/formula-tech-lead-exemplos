# Teste do validador

`demanda-com-problemas/` tem quatro erros de propósito. Serve para ver o validador reclamar e para o check do PR garantir que ele continua funcionando.

```
java tools/ValidaDemanda.java testes/demanda-com-problemas
```

Saída esperada, com código 1:

```
demanda-com-problemas: 4 erro(s) (aprovações: 3 de 3)
  - P-02 está sem resposta e a aprovação 1 já foi marcada
  - contrato PedidoSeparado.v2 não existe em catalogo/contratos
  - T-03 usa repositório fora do catálogo: casa-mensageiro
  - CA-05 não tem teste
```
