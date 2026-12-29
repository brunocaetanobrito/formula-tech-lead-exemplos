---
name: validar-demanda
description: Roda o validador em Java e explica cada erro de uma demanda. Use depois da aprovação 3, antes de abrir um PR ou quando o check do PR falhar.
argument-hint: "[pasta da demanda]"
---
# Validar uma demanda

1. Rode na raiz do repositório da squad. Precisa de Java 21 e do agente padrão, que tem terminal:

   ```
   java tools/ValidaDemanda.java demandas/NOME-DA-PASTA
   ```

   Sem a pasta, ele confere todas as demandas.
2. Mostre a saída como veio.
3. Para cada erro, diga em uma linha qual arquivo corrige e quem costuma corrigir:
   - pergunta sem resposta: uma pessoa, em `02-gap.md`;
   - contrato que não existe: Arquiteto, ou falta criar o arquivo em `catalogo/contratos/`;
   - repositório fora do catálogo: Planejador, ou falta uma linha em `catalogo/sistema.md`;
   - critério sem tarefa: Planejador;
   - critério sem teste: QA;
   - campo do modelo sem preencher: o papel dono do arquivo.
4. Não corrija nada sem a pessoa pedir. Não marque aprovação.

O validador confere códigos e ligações. Se o texto está bom, quem julga é uma pessoa.
