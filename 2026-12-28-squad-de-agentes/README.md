# Squad agêntica de exemplo

Um modelo de repositório central para levar uma demanda do pedido do cliente até o plano de implementação, em uma solução com vários repositórios. Usa agentes personalizados do GitHub Copilot, documentos versionados e três aprovações humanas.

A Casa Tijolo, os personagens e as regras são fictícios. Material da newsletter Fórmula Tech Lead.

## Como funciona

1. Uma pessoa registra o pedido.
2. O Maestro chama PO e Analista de Gap e mostra as perguntas. Respondidas, o Analista confere se alguma resposta abriu outra. **Aprovação 1**: história e respostas.
3. O Maestro chama Arquiteto e DBA. **Aprovação 2**: arquitetura e dados.
4. O Maestro chama Planejador, QA e Revisor. **Aprovação 3**: plano e testes.
5. Uma pessoa abre uma issue por tarefa, no repositório certo. O time implementa com PR e revisão, e o Testador ajuda com os testes.
6. O que a demanda ensinou volta para `catalogo/`, também por PR.

## Estrutura

| Pasta | O que tem |
|---|---|
| `.github/agents/` | Os nove papéis |
| `AGENTS.md` | Regras que valem para todos |
| `catalogo/` | Repositórios, regras de negócio, glossário e contratos de mensagem |
| `demandas/` | Uma pasta por demanda, com a DEM-001 completa |
| `modelos/` | Documentos em branco |
| `tools/ValidaDemanda.java` | Confere a rastreabilidade entre os documentos |
| `testes/demanda-com-problemas/` | Demanda com quatro erros de propósito |
| `opcional/` | Conexão com Jira e Confluence, e navegador para o Testador |

## Primeiro uso

Precisa de VS Code com GitHub Copilot e, para o validador, Java 21.

Este exemplo é uma pasta do repositório de exemplos da newsletter. Rode os comandos de dentro dela:

```
git clone https://github.com/brunocaetanobrito/formula-tech-lead-exemplos.git
cd formula-tech-lead-exemplos/2026-12-28-squad-de-agentes
java tools/ValidaDemanda.java
java tools/ValidaDemanda.java testes/demanda-com-problemas
```

O primeiro comando `java` mostra `DEM-001-retirada-em-2-horas: ok (aprovações: 3 de 3)`. O segundo mostra quatro erros e sai com código 1.

Depois:

1. Abra no VS Code a pasta `2026-12-28-squad-de-agentes`, e não o repositório de exemplos inteiro. É assim que os agentes de `.github/agents/` aparecem. Depois escolha o harness **Copilot** no chat e selecione o agente **Maestro**.
2. Envie: `Nova demanda: o cliente quer trocar de loja depois da compra.`
3. Confira na conversa se o Maestro chamou mesmo o PO e o Analista de Gap como subagentes.
4. Responda as perguntas em `02-gap.md` e envie: `Respondi as perguntas.`
5. Quando não sobrar pergunta, marque a aprovação 1 em `aprovacoes.md` e envie: `Continue a demanda.`

## Para usar na sua solução

1. Crie um repositório só para a squad e copie para a raiz dele tudo o que está nesta pasta, inclusive `.github/`.
2. Troque o conteúdo de `catalogo/` pelos seus repositórios, regras e contratos. Comece pelas dez regras que mais geram retrabalho.
3. Em `casa-tijolo.code-workspace`, coloque os seus repositórios depois da pasta da squad, que fica em primeiro.
4. Troque os donos em `.github/CODEOWNERS` e exija a revisão deles e o check `valida` na proteção da branch. O GitHub não deixa a pessoa aprovar o próprio PR, então isso pede pelo menos duas pessoas.

O passo 1 é importante: o GitHub só lê `CODEOWNERS`, workflows e formulários de issue a partir da raiz do repositório. Dentro desta pasta de exemplo, esses três arquivos servem só de modelo e não rodam. O validador roda daqui mesmo, e o VS Code encontra os agentes quando você abre esta pasta.

## Limites

- Os agentes foram escritos conforme a documentação do VS Code de dezembro de 2026. Confira a página de agentes personalizados se algum campo mudar.
- A DEM-001 foi escrita como modelo do formato esperado. A saída dos seus agentes vai variar.
- Instrução orienta o agente e não garante obediência. A trava de verdade é a lista de ferramentas, a revisão do PR e a proteção da branch.
- O validador confere códigos, não a qualidade do texto.
- Só use com dados que a política da sua empresa permite enviar para a ferramenta.
