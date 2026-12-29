# Segundo exemplo: plataforma de cursos (fictícia)

Dois repositórios, um banco, sem fila e sem Kafka. Serve para mostrar que a mesma estrutura cabe em uma solução pequena e em outra tecnologia.

Compare com a Casa Tijolo:

| | Casa Tijolo | Plataforma de cursos |
|---|---|---|
| Repositórios | cinco | dois |
| Conversa entre eles | HTTP, fila e tópico | HTTP |
| Catálogo | completo, com contratos e decisões | só o que o time usa |
| Demanda | aprovada, pronta para virar código | entregue, com `07-entrega.md` preenchido |

Aqui o catálogo já traz o que a demanda ensinou. As regras alteradas dizem de onde veio a mudança.

Para conferir, na raiz da squad:

```
java tools/ValidaDemanda.java exemplos/plataforma-de-cursos/demandas/DEM-001-certificado
```
