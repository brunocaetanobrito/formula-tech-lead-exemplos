# Ferramentas externas (opcional)

O exemplo funciona sem nenhuma delas.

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
