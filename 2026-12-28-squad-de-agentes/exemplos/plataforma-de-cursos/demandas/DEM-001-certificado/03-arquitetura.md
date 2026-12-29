# Arquitetura

## O que muda por repositório

- cursos-api: emite, corrige o nome, gera o PDF e responde à conferência pública.
- cursos-web: tela de certificado e página de conferência.

## Fluxo

1. cursos-web pede a emissão por HTTP (síncrono), com o nome confirmado.
2. cursos-api confere a RN-01, grava o certificado e devolve o código.
3. cursos-web baixa o PDF por HTTP (síncrono). cursos-api gera o arquivo com os dados gravados.
4. Quem recebe o certificado consulta o código na página pública.

## Contratos

- Nenhum contrato de mensagem. As rotas novas entram no OpenAPI da cursos-api.

## Quando falha

- Clique duplo ou nova tentativa: a chave única por aluno e curso devolve o certificado que já existe.
- Geração do PDF com erro: o certificado continua emitido, e o aluno tenta baixar de novo.
- Código que não existe: a página diz "Código não encontrado", sem dar pista de outros códigos.

## Segurança e dados pessoais

- Só o dono emite e baixa. A conferência é pública e mostra apenas o que está no certificado (PRI-02).
- O código é aleatório. Um número em sequência deixaria qualquer pessoa listar os alunos.
- Corrigir nome exige o perfil de suporte, e a correção fica registrada.

## Decisões

### AD-01: gerar o PDF no download
- Decisão: guardar os dados e gerar o arquivo quando alguém pede.
- Alternativa descartada: guardar um arquivo por certificado.
- Motivo: menos um lugar com dado pessoal. Virou a decisão 0001 do catálogo.

### AD-02: chamada direta, sem fila
- Decisão: a emissão responde na mesma chamada.
- Alternativa descartada: pedir por fila e avisar por e-mail.
- Motivo: gravar uma linha e montar um PDF cabe na resposta. A fila traria mais peças sem resolver problema que exista hoje.
