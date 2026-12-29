# Dados

## Mudanças

- casa-pedidos-api: tabelas `outbox` e `mensagem_processada`.
- casa-loja-worker e casa-notificador: as mesmas tabelas, cada um no seu banco, conforme o que publica e consome.

## Script proposto

```sql
CREATE TABLE outbox (
    event_id     UNIQUEIDENTIFIER NOT NULL PRIMARY KEY NONCLUSTERED,
    tipo         VARCHAR(100)     NOT NULL,
    chave        VARCHAR(50)      NOT NULL,
    conteudo     NVARCHAR(MAX)    NOT NULL,
    criado_em    DATETIME2        NOT NULL DEFAULT SYSUTCDATETIME(),
    publicado_em DATETIME2        NULL
);

CREATE TABLE mensagem_processada (
    event_id      UNIQUEIDENTIFIER NOT NULL,
    consumidor    VARCHAR(50)      NOT NULL,
    processado_em DATETIME2        NOT NULL DEFAULT SYSUTCDATETIME(),
    CONSTRAINT pk_mensagem_processada PRIMARY KEY (event_id, consumidor)
);
```

As duas tabelas são novas, então a versão que está no ar continua funcionando.

## Índices e a consulta que justifica

```sql
-- O publicador busca o que ainda não saiu, do mais antigo para o mais novo.
CREATE INDEX ix_outbox_pendente ON outbox (criado_em) WHERE publicado_em IS NULL;
```

## Concorrência

A chave primária de `mensagem_processada` decide: duas instâncias tentam gravar o mesmo `event_id` e só uma consegue.

## Como desfazer

Desligar a opção de retirada, esperar a `outbox` esvaziar e só então remover as tabelas.
