# Comparação com outras estruturas

Consulta feita em 28/12/2026, na documentação e nos repositórios públicos ligados abaixo. Nessas fontes não apareceu uma estrutura oficial única para uma solução com vários repositórios. Existem peças oficiais e projetos com ideias parecidas. Este exemplo junta as que ajudam a explicar o conceito.

## O que é oficial e está igual aqui

| Peça | Onde a documentação manda colocar | Neste exemplo |
|---|---|---|
| Agentes personalizados | `.github/agents/*.agent.md` | igual |
| Instruções do projeto | `AGENTS.md` ou `.github/copilot-instructions.md` | `AGENTS.md` |
| Instruções por pasta | `.github/instructions/*.instructions.md`, com `applyTo` | igual |
| Skills | `.github/skills/nome/SKILL.md` | igual |
| Registro de decisões | um arquivo por decisão, que não é editado depois de aceito | `catalogo/decisoes/` |

Fontes: [personalização no VS Code](https://code.visualstudio.com/docs/agent-customization/overview), [resumo de personalização do GitHub Copilot](https://docs.github.com/en/copilot/reference/customization-cheat-sheet) e [registro de decisões no Azure Well-Architected](https://learn.microsoft.com/azure/well-architected/architect-role/architecture-decision-record).

Os arquivos de prompt (`.prompt.md`) ficaram de fora: a documentação do VS Code os trata como legado e indica skills para trabalho novo.

## Projetos com ideias parecidas

| Projeto | O que tem de parecido | O que é diferente |
|---|---|---|
| [GitHub Spec Kit](https://github.com/github/spec-kit) | Princípios em um arquivo ("constitution"), uma pasta por funcionalidade com `spec.md`, `plan.md` e `tasks.md`, e uma etapa para tirar dúvidas | O modelo padrão mora junto do código, no mesmo repositório. Para vários repositórios há extensões da comunidade |
| [OpenSpec](https://github.com/Fission-AI/OpenSpec) | Separa o que vale hoje (`specs/`) do que está em andamento (`changes/`), como `catalogo/` e `demandas/`. O recurso "stores", em beta, guarda o planejamento em um repositório próprio para várias bases de código | É uma ferramenta de linha de comando, com formato próprio de arquivos |
| [Microsoft HVE Core](https://github.com/microsoft/hve-core) | Subagentes escondidos da lista e com poucas ferramentas. Só pessoas marcam caixa de revisão | É um conjunto de plugins e skills para instalar, e não um modelo de repositório de planejamento |
| [Squad](https://github.com/bradygaster/squad) | Time de agentes em arquivos, com papéis e decisões registradas | O time mora em `.squad/`, dentro do projeto, e também escreve código |
| [BMad Method](https://github.com/bmad-code-org/BMAD-METHOD) | Papéis de análise, produto, arquitetura e teste. O processo muda de tamanho conforme a mudança | Método completo, com instalador e módulos |

## O que este exemplo acrescenta

- Um repositório só para planejar, com o catálogo da solução inteira.
- Um passo que procura contradição entre o pedido e as regras que já existem.
- Três aprovações de pessoas e um script que confere se nada ficou solto.
- O caminho de volta: o que a demanda ensinou entra no catálogo.

## Qual usar?

- Um repositório só e vontade de começar hoje: o Spec Kit ou o OpenSpec já vêm prontos.
- Vários repositórios e regras espalhadas: comece por este modelo e tire o que não usar.
- Já usa um deles? Aproveite só a ideia do `catalogo/` e da análise de gap.
