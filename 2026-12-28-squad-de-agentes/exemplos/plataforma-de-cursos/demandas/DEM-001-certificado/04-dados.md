# Dados

## Mudanças

- cursos-api: tabela `certificado`.

## Script proposto

```sql
CREATE TABLE certificado (
    id            bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo        uuid         NOT NULL UNIQUE DEFAULT gen_random_uuid(),
    aluno_id      bigint       NOT NULL,
    curso_id      bigint       NOT NULL,
    nome_completo varchar(200) NOT NULL,
    carga_horaria integer      NOT NULL,
    concluido_em  date         NOT NULL,
    emitido_em    timestamptz  NOT NULL DEFAULT now(),
    CONSTRAINT uq_certificado_aluno_curso UNIQUE (aluno_id, curso_id)
);
```

A tabela é nova. A versão que está no ar continua funcionando.

## Índices e a consulta que justifica

- Nenhum além dos dois criados pelas restrições únicas: um atende a conferência por código, o outro atende a busca por aluno e curso.

## Concorrência

- Dois pedidos ao mesmo tempo: a restrição única deixa gravar um só. O segundo lê o que já existe e devolve o mesmo código.

## Como desfazer

- Desligar a tela. A tabela pode ficar, porque nada mais depende dela.
