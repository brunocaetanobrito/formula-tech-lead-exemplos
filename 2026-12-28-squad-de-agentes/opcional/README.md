# Opcional

O exemplo funciona sem nada desta pasta. Traga uma peça por vez, quando ela resolver um problema que o time já tem.

## Papéis a mais

`agentes/` tem dois papéis prontos: Segurança e Operação. Para usar:

1. Copie o arquivo para `.github/agents/`.
2. Em `.github/agents/maestro.agent.md`, na etapa 2, acrescente a chamada depois do Arquiteto. Exemplo: "Chame Segurança com `03-arquitetura.md` e leve cada achado para o Arquiteto."

Papel novo custa leitura e consumo. Se ele não mudou nenhuma decisão em três demandas, tire.

## Jira e Confluence

Para o Analista de Gap ler histórias e páginas que já existem:

1. Copie `mcp-atlassian.json` para `.mcp.json` na raiz do repositório.
2. Em `.github/agents/analista-de-gap.agent.md`, troque a linha de ferramentas por `tools: ['read', 'search', 'atlassian/*']`.
3. Abra uma sessão nova e faça o login quando a ferramenta pedir.

A lista `tools` do arquivo só libera leitura e busca. O servidor respeita as permissões da sua conta.
Use apenas com autorização de quem administra o Jira e o Confluence da sua empresa.

## Navegador para o Testador

Para o Testador percorrer a tela em ambiente de teste, some o servidor de `mcp-playwright.json` ao seu `.mcp.json` e troque a linha de ferramentas de `.github/agents/testador.agent.md` por `tools: ['read', 'search', 'edit', 'execute', 'playwright/*']`. Pede Node.js 18 ou mais novo.

A versão está presa de propósito. Atualize por PR, depois de ler o que mudou. Use conta de teste, nunca a de um cliente.

Estes arquivos seguem a documentação oficial e não foram testados contra uma conta real.
