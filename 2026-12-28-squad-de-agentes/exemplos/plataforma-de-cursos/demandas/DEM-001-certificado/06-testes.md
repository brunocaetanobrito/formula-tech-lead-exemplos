# Testes

| Teste | Cobre | Cenário | Tipo | Repositório |
|---|---|---|---|---|
| TS-01 | CA-01 | Aluno com nota final 7 emite, e o PDF traz os cinco campos | integração | cursos-api |
| TS-02 | CA-02 | Prova sem correção: a emissão é recusada com "em correção" | unidade | cursos-api |
| TS-03 | CA-03 | A carga do curso sobe de 10 para 12 horas depois da conclusão: o PDF mostra 10 | integração | cursos-api |
| TS-04 | CA-04 | Dois pedidos ao mesmo tempo: uma linha gravada e o mesmo código nas duas respostas | integração | cursos-api |
| TS-05 | CA-05 | A conferência não devolve e-mail nem identificador do aluno | contrato | cursos-api |
| TS-06 | CA-01, CA-04 | Outro aluno tenta baixar o certificado: acesso negado | integração | cursos-api |
| TS-07 | CA-01, CA-02 | A tela mostra o botão ou o aviso de correção, conforme a resposta da API | unidade | cursos-web |
