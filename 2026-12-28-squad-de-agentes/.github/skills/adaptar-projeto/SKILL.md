---
name: adaptar-projeto
description: Troca o exemplo da Casa Tijolo pelo catálogo do projeto da pessoa. Use quando alguém quiser usar esta estrutura na própria solução, começar do zero ou preencher catalogo/.
argument-hint: "[nome do projeto]"
disable-model-invocation: true
---
# Adaptar esta estrutura ao meu projeto

Objetivo: sair com um `catalogo/` pequeno e verdadeiro, revisado por uma pessoa. Trabalhe em uma branch.

1. Explique em duas frases o que vai fazer e pergunte quais repositórios fazem parte da solução. Um só também serve.
2. Leia os repositórios que estiverem abertos: README, arquivos de build, pipelines, migrations e contratos de API. Não leia arquivo de segredo.
3. Monte `catalogo/sistema.md` a partir de `modelos/catalogo/sistema.md`. Cada linha cita o arquivo de onde veio a informação.
4. Pergunte, uma de cada vez:
   - Quais regras o time mais esquece? Comece com três e pare em dez.
   - Que palavra cada área explica de um jeito diferente?
   - O que nunca pode acontecer?
   - Que escolha técnica já está feita e não deve ser discutida toda vez?
5. Com as respostas, preencha `regras-de-negocio.md`, `glossario.md` e `principios.md`. Use as palavras da pessoa.
6. Não sabe? Escreva `PREENCHA` e siga. Suposição no catálogo contamina todas as demandas.
7. Pergunte se a pessoa quer apagar a DEM-001 e os contratos da Casa Tijolo. Só apague com o sim.
8. Mostre a lista do que ficou com `PREENCHA` e quem poderia responder.
9. Sugira a primeira demanda: uma pequena, já entregue, rodada só até a aprovação 1. Se as perguntas não lembrarem nada do que doeu, falta regra no catálogo.

Ao terminar, a pessoa abre o PR. O dono de cada regra revisa.
