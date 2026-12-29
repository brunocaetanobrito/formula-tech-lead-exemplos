# Evoluir com a maturidade

Os níveis abaixo são uma sugestão deste exemplo, e não um modelo oficial. Suba um nível quando o anterior já for hábito.

| Nível | O que usar | Sinal de que dá para subir |
|---|---|---|
| 1. Experimentar | Um catálogo com cerca de cinco regras. Maestro, PO e Analista de Gap. Só a aprovação 1. | As perguntas do agente mudaram pelo menos uma história antes do código. |
| 2. Time | Os nove papéis, as três aprovações, o validador no PR e o `AGENTS.md` em cada repositório da solução. | O time atualiza o catálogo sem ninguém cobrar. |
| 3. Vários times | Contratos e decisões com dono, papéis de Segurança e Operação, leitura do Jira e do Confluence. | Outro time quer usar os mesmos agentes. |
| 4. Empresa | Agentes compartilhados pela organização, avaliação dos agentes e números acompanhados. | O custo e o ganho aparecem em um relatório que alguém lê. |

## O que muda em cada nível

**Nível 1.** Apague sem medo o que não usar. Um arquivo com cinco regras verdadeiras vale mais que dez pastas vazias.

**Nível 2.** O risco é virar burocracia. Demanda pequena tem documento pequeno: "Nada muda" com o motivo é uma resposta válida para arquitetura e dados.

**Nível 3.** O catálogo passa a ter mais de um dono. Quem é dono da regra revisa o PR dela, pelo `CODEOWNERS`.

**Nível 4.** No GitHub, agentes de uma organização ficam na pasta `agents/` do repositório `.github` ou `.github-private` ([documentação](https://docs.github.com/en/copilot/how-tos/administer-copilot/manage-for-organization/prepare-for-custom-agents)). O catálogo continua com cada solução.

## Números que ajudam a decidir

- Perguntas respondidas antes do código, por demanda.
- Regras descobertas depois do código, por demanda. Este precisa cair.
- Tempo entre o pedido e a aprovação 1.
- Consumo do Copilot por demanda.

## Quando mudar um agente

Trate a instrução como código. Guarde uma demanda conhecida, rode antes e depois da mudança e compare. Se o resultado piorou, volte.
