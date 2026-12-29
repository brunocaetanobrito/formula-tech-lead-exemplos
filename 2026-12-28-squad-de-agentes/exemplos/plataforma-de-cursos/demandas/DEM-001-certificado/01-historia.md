# História

**Como** aluno que concluiu um curso
**Quero** baixar o meu certificado no site
**Para** comprovar o que estudei sem depender do suporte

## Critérios de aceite

### CA-01: certificado liberado
- Dado um aluno que concluiu o curso
- Quando ele confirma o nome completo e pede o certificado
- Então ele baixa um PDF com nome, curso, carga horária, data da conclusão e código

### CA-02: prova ainda em correção
- Dado um aluno que assistiu a tudo e fez a prova
- Quando a questão aberta ainda não foi corrigida
- Então o site mostra "Em correção, até 2 dias úteis" e não oferece o certificado

### CA-03: carga horária da conclusão
- Dado um curso que ganhou aulas depois da conclusão
- Quando o aluno baixa o certificado de novo
- Então a carga horária continua a do dia em que ele concluiu

### CA-04: um certificado por curso
- Dado um certificado já emitido
- Quando o aluno pede de novo, ou clica duas vezes
- Então ele recebe o mesmo certificado, com o mesmo código

### CA-05: conferência pública
- Dado um código de certificado
- Quando uma empresa consulta a página de conferência
- Então ela vê nome, curso, carga horária e data, e nenhum outro dado do aluno

## Como vamos medir

- Chamados pedindo certificado, por semana, na ferramenta de suporte.

## Suposições

- O e-mail do aluno não aparece no certificado.

## Fora do escopo

- Assinatura digital e certificado em inglês.

## Termos sem definição

- Nenhum. "Concluir" e "nota final" estão no glossário.
