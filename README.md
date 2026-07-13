# Questão 1

Objetivo: encontrar registros órfãos em `Pessoa`, ou seja, pessoas que
não possuem correspondência em `Fisica` (`fisc_pessoa` é FK para `pess_id`).

```sql
SELECT p.*
FROM Pessoa p
LEFT JOIN Fisica f ON f.fisc_pessoa = p.pess_id
WHERE f.fisc_pessoa IS NULL;
```

O `LEFT JOIN` traz todas as pessoas, preenchendo com `NULL` as colunas de
`Fisica` quando não há par. O filtro `IS NULL` isola justamente essas linhas.

Evitei `NOT IN`: caso `fisc_pessoa` contenha `NULL`, o resultado viria vazio.

# Questão 2

Console app Java. Agrupa funcionários por setor, lista os dependentes
de cada um e totaliza a quantidade por setor. Dados em memória.

## Rodando

Requer JDK 17+ e Maven.

    mvn clean compile exec:java

## Estrutura

    br.com.gestaofuncionarios
    ├── Main.java              # monta as dependências
    ├── model/                 # Setor, Funcionario, Dependente
    ├── repository/            # interface + implementação em memória
    ├── factory/               # geração da massa de dados
    ├── service/               # agrupamento e ordenação
    └── view/                  # saída no console

## Notas

- `InMemoryFuncionarioRepository` é Singleton (holder estático).
- `MassaDeDadosFactory` isola a criação dos dados de teste.
- `Setor` usa `equals`/`hashCode` apenas pelo código, por ser a chave de agrupamento.
- O `Service` não imprime nada — quem exibe é a `view`.