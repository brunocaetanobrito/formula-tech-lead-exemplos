# Adaptar ao seu projeto

A estrutura não depende de linguagem, nuvem ou mensageria. O que muda é o conteúdo de `catalogo/`.

## Antes de copiar

| A sua solução é... | O que fazer |
|---|---|
| Um repositório só | Dá para usar a mesma estrutura dentro dele. As pastas de `.github/` se juntam às que já existem. |
| Um monólito e um frontend | Use este repositório separado e um catálogo pequeno. Veja `exemplos/plataforma-de-cursos/`. |
| Vários serviços | Use este repositório separado, com contratos e decisões. Veja `catalogo/` e a DEM-001. |
| Um sistema antigo, sem documentação | Comece só com `regras-de-negocio.md`. Cada demanda completa um pedaço do resto. |

## Passo a passo

1. Crie um repositório e copie para a raiz tudo o que está nesta pasta, inclusive `.github/`.
2. Preencha `catalogo/` a partir de `modelos/catalogo/`. No chat, com o agente padrão, `/adaptar-projeto` faz as perguntas e monta o rascunho. Uma pessoa revisa.
3. Em `casa-tijolo.code-workspace`, coloque os seus repositórios depois da pasta da squad e troque o nome do arquivo. A squad fica em primeiro porque, na janela Agents, o `AGENTS.md` é lido da pasta padrão.
4. Copie `modelos/repositorio-da-solucao/` para cada repositório da solução, conforme o `LEIA-ME.md` de lá.
5. Troque os donos em `.github/CODEOWNERS`. Exija a revisão deles e o check `valida` na proteção da branch. Ninguém aprova o próprio PR no GitHub, então isso pede pelo menos duas pessoas.
6. Apague a DEM-001, os contratos e as decisões da Casa Tijolo, e a pasta `exemplos/`, quando não precisar mais deles. Tire do workflow o passo que confere o segundo exemplo.

O GitHub só lê `CODEOWNERS`, workflows e formulários a partir da raiz do repositório. Enquanto este exemplo estiver em uma pasta, esses arquivos servem de modelo.

## Como saber se funcionou

Escolha uma demanda pequena que já foi entregue. Rode até a aprovação 1 e compare as perguntas do agente com os problemas que apareceram de verdade. Se ele não encontrou nada do que doeu, falta regra no catálogo.
