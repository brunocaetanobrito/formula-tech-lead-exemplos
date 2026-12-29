# Squad agêntica de exemplo

Um modelo de repositório central para levar uma demanda do pedido do cliente até o plano de implementação. Usa agentes personalizados do GitHub Copilot, documentos versionados e três aprovações de pessoas.

> **Isto é um exemplo para explicar um conceito.** Não é um padrão oficial nem um produto pronto. Comece com pouco, tire o que não usar e aprimore a estrutura conforme a maturidade da empresa e do projeto. O [guia 2](guias/2-evoluir-com-a-maturidade.md) sugere por onde.

A Casa Tijolo, a plataforma de cursos, os personagens e as regras são fictícios. Material da newsletter Fórmula Tech Lead.

## Primeiro uso

Precisa de VS Code com GitHub Copilot e, para o validador, Java 21. Este exemplo é uma pasta do repositório de exemplos da newsletter. Rode os comandos de dentro dela:

```
git clone https://github.com/brunocaetanobrito/formula-tech-lead-exemplos.git
cd formula-tech-lead-exemplos/2026-12-28-squad-de-agentes
java tools/ValidaDemanda.java
java tools/ValidaDemanda.java testes/demanda-com-problemas
```

O primeiro comando `java` mostra `DEM-001-retirada-em-2-horas: ok (aprovações: 3 de 3)`. O segundo mostra quatro erros e sai com código 1.

## Como iniciar uma demanda

1. Abra no VS Code a pasta `2026-12-28-squad-de-agentes`, e não o repositório de exemplos inteiro. É assim que os agentes de `.github/agents/` aparecem.
2. No chat, escolha o harness **Copilot** e o agente **Maestro**.
3. Envie o pedido com as palavras do cliente: `Nova demanda: o cliente quer trocar de loja depois da compra.`
4. Confira na conversa se o Maestro chamou mesmo o PO e o Analista de Gap como subagentes. Ele cria uma pasta em `demandas/` e para com as perguntas.
5. Responda em `02-gap.md`. Troque `[ ]` por `[x]`, escreva a resposta com o seu nome e a data, e envie: `Respondi as perguntas.`

   ```
   - [x] P-01 (negócio): até quando o cliente pode trocar de loja?
     - Resposta: até a loja separar o pedido. (Seu nome, 2026-12-29)
   ```

6. Quando não sobrar pergunta, marque a aprovação 1 em `aprovacoes.md` e envie: `Continue a demanda.` Faça o mesmo nas aprovações 2 e 3.
7. Abra uma issue por tarefa, no repositório certo. O time implementa com PR e revisão, e o agente Testador ajuda com os testes.
8. Entregou? Com o agente padrão, use `/fechar-demanda`. O que a demanda ensinou volta para `catalogo/`, por PR.

## Para que serve cada pasta

| Pasta ou arquivo | O que é | Quem mexe |
|---|---|---|
| `catalogo/` | A memória da solução: sistema, regras, glossário, princípios, contratos e decisões | Pessoas, por PR |
| `.github/agents/` | Os nove papéis, um arquivo para cada | O time, por PR |
| `.github/skills/` | Três rotinas prontas: `/adaptar-projeto`, `/validar-demanda` e `/fechar-demanda` | O time, por PR |
| `.github/instructions/` | Regras que valem só para `demandas/` ou `catalogo/` | O time, por PR |
| `demandas/` | Uma pasta por pedido, do texto do cliente até a entrega | O Maestro grava, pessoas respondem e aprovam |
| `modelos/` | Documentos em branco, com exemplo em cada campo: demanda, catálogo e o que copiar para cada repositório da solução | O time |
| `exemplos/` | A mesma estrutura em um projeto pequeno, sem mensageria, com a demanda já entregue | Ninguém. É para ler |
| `guias/` | Como adaptar, como evoluir e a comparação com outras estruturas | O time |
| `tools/` | O validador, um arquivo Java sem dependências | O time |
| `testes/` | Uma demanda com quatro erros de propósito | O time |
| `opcional/` | Papéis de Segurança e Operação, Jira, Confluence e navegador | Quem precisar |
| `AGENTS.md` | Regras que valem para todos os agentes | O time, por PR |

## O que tem dentro de uma demanda

| Arquivo | Conteúdo | Quem prepara |
|---|---|---|
| `00-pedido.md` | As palavras do cliente | Maestro |
| `01-historia.md` | História, critérios de aceite e como medir | PO |
| `02-gap.md` | O que existe, o que falta, contradições e perguntas | Analista de Gap |
| `03-arquitetura.md` | Fluxo, contratos, falhas, segurança e decisões | Arquiteto |
| `04-dados.md` | Script, índices, concorrência e como desfazer | DBA |
| `05-plano.md` | Uma tarefa por repositório e o que muda no catálogo | Planejador |
| `06-testes.md` | Um teste, no mínimo, para cada critério | QA |
| `07-entrega.md` | O que saiu, o que foi medido e o que ensinou | Uma pessoa, com `/fechar-demanda` |
| `aprovacoes.md` | As três caixas | Só pessoas |

A DEM-001 da Casa Tijolo está aprovada e pronta para virar código, por isso ainda não tem o `07`. Para ver uma demanda fechada, abra a de [certificado](exemplos/plataforma-de-cursos/demandas/DEM-001-certificado).

## Para usar no seu projeto

Siga o [guia 1](guias/1-adaptar-ao-seu-projeto.md). Ele serve para um repositório só, um monólito com frontend ou vários serviços, em qualquer linguagem.

Um aviso: o GitHub só lê `CODEOWNERS`, workflows e formulários de issue a partir da raiz do repositório. Dentro desta pasta de exemplo, esses arquivos servem de modelo e não rodam.

## Outras estruturas

A [comparação](guias/3-comparacao-com-outras-estruturas.md) mostra o que é oficial na documentação do VS Code e do GitHub e o que muda em relação a Spec Kit, OpenSpec, HVE Core, Squad e BMad Method.

## Limites

- Os agentes e as skills foram escritos conforme a documentação do VS Code de dezembro de 2026 e ainda não foram executados no Copilot. Confira a conversa nas primeiras vezes.
- As demandas de exemplo foram escritas como modelo do formato esperado. A saída dos seus agentes vai variar.
- Instrução orienta o agente e não garante obediência. A trava de verdade é a lista de ferramentas, a revisão do PR e a proteção da branch.
- O validador confere códigos, não a qualidade do texto.
- Só use com dados que a política da sua empresa permite enviar para a ferramenta.
