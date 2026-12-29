# Análise de gap

## Já existe

- Registro de aulas assistidas e notas (cursos-api, `catalogo/sistema.md`).

## Falta

- cursos-api: emissão, download e consulta por código.
- cursos-web: tela de certificado e página pública de conferência.

## Dependências

- Suporte: passa a corrigir nome digitado errado. O pedido não citava essa parte.

## Contradições

| Regra | Conflita com | Por quê |
|---|---|---|
| RN-02 | "Na hora" | A questão aberta leva até 2 dias úteis para ser corrigida. |
| RN-03 | "Com o nome dele" | O perfil aceita apelido, e o certificado sairia com ele. |
| RN-04 | "A carga horária" | A carga muda quando entra aula nova. |

## Perguntas

- [x] P-01 (Coordenação): "terminar o curso" é assistir a tudo ou ter a nota final? Liberar antes entrega certificado a quem pode reprovar.
  - Resposta: ter a nota final. Enquanto isso, mostrar "Em correção". (Coordenação, 2026-11-04)
- [x] P-02 (Suporte): que nome vai no certificado? Usar o perfil é mais rápido e pode sair apelido; perguntar cria um passo.
  - Resposta: perguntar o nome completo na emissão e pedir confirmação. (Suporte, 2026-11-04)
- [x] P-03 (Coordenação): qual carga horária aparece, a de hoje ou a do dia da conclusão?
  - Resposta: a do dia da conclusão. (Coordenação, 2026-11-04)
- [x] P-04 (Suporte, aberta pela resposta da P-02): e se o aluno confirmar o nome com erro?
  - Resposta: o suporte corrige. O código continua o mesmo. (Suporte, 2026-11-05)
