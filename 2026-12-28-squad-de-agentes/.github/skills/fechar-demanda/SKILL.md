---
name: fechar-demanda
description: Monta o rascunho de 07-entrega.md e a lista do que muda no catálogo quando uma demanda vai para o ar. Use depois que os PRs das tarefas foram entregues.
argument-hint: "[pasta da demanda]"
disable-model-invocation: true
---
# Fechar uma demanda

1. Leia a pasta da demanda e `modelos/demanda/07-entrega.md`.
2. Pergunte o que só a pessoa sabe: links das issues e dos PRs, o que ficou diferente do plano, o número que foi medido e o que surpreendeu o time.
3. Grave `07-entrega.md`. Número que ninguém mediu fica como "ainda não medido".
4. Compare "O que muda no catálogo", em `05-plano.md`, com o que está em `catalogo/`. Mostre o texto de cada mudança que falta.
5. Se uma decisão (AD-XX) deve valer para as próximas demandas, proponha o arquivo em `catalogo/decisoes/`, a partir de `modelos/catalogo/decisao.md`.
6. Se uma pergunta importante só apareceu tarde, sugira a frase que faltou na instrução do agente.
7. Só edite `catalogo/` ou `.github/agents/` se a pessoa confirmar. A revisão é por PR.
