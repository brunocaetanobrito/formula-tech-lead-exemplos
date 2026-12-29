# Sistema da plataforma de cursos (empresa fictícia)

## Repositórios

| Repositório | O que faz | Tecnologia | Dono |
|---|---|---|---|
| cursos-web | Site do aluno | React | Time Plataforma |
| cursos-api | Matrícula, aulas, notas e certificados | .NET, PostgreSQL | Time Plataforma |

## Como eles conversam

| De | Para | Como | Contrato |
|---|---|---|---|
| cursos-web | cursos-api | HTTP | OpenAPI publicado pela própria API |

## Como testar cada repositório

| Repositório | Comando |
|---|---|
| cursos-web | `npm test` |
| cursos-api | `dotnet test` |

## Fatos que mudam decisão

- Um time só cuida dos dois repositórios.
- A prova tem uma questão aberta, corrigida por uma pessoa. A nota final não sai na hora.
