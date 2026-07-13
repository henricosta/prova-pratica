# Prova Prática

![Demonstração](demo.gif)

## Questão 1 — SQL

### Solução

> Arquivo: [`Questão_1.sql`](Questão_1.sql)

```sql
SELECT p.pess_id, p.Nome
FROM Pessoa p
LEFT JOIN Fisica f ON p.pess_id = f.fisc_pessoa
WHERE f.fisc_pessoa IS NULL;
```

O `LEFT JOIN` retorna todas as linhas da tabela `Pessoa`, mesmo que não exista correspondência em `Fisica`. Quando não há correspondência, as colunas de `Fisica` vêm como `NULL`. O `WHERE f.fisc_pessoa IS NULL` filtra esses casos.

---

## Questão 2 — Gestão de Funcionários (Java)

### Entidades

| Entidade | Atributos |
|----------|-----------|
| **Setor** | `id`, `codigo`, `descricao` |
| **Funcionario** | `id`, `nome`, `nascimento`, `matricula`, `setor`, `dependentes` |
| **Dependente** | `id`, `nome`, `nascimento` |

### Estrutura

```
src/main/java/com/pedrohenrique/funcionarios/
├── Main.java
├── model/
│   ├── Setor.java
│   ├── Dependente.java
│   └── Funcionario.java
├── db/
│   └── Database.java
├── util/
│   └── MassaDadosUtil.java
└── service/
    └── FuncionarioService.java
```

### Padrões de projeto

- **Singleton**: `Database` — instância única do banco em memória

### Como executar

#### Java

```bash
mvn compile -q && java -cp target/classes com.pedrohenrique.funcionarios.Main
```

#### Testes

```bash
mvn test
```

#### Docker

```bash
docker compose up
```

### Exemplo de saída 

```
>>> Inserindo novo funcionário...
Funcionário inserido: Roberto Almeida | Matrícula: MAT-2000 | Nasc: 1985-07-20

>>> Atualizando nome do funcionário...
Nome atualizado com sucesso!

>>> Adicionando dependente...
Dependente adicionado: Clara Almeida

 SETOR: Financeiro (Código: FIN-001) - Total: 2 funcionário(s)
 --------------------------------------------------
   > Ana Souza | Matrícula: MAT-1001 | Nasc: 15/03/1990
       Dependentes:
         - João Souza (10/05/2015)
         - Maria Souza (22/08/2018)
   > Bruno Costa | Matrícula: MAT-1002 | Nasc: 20/07/1988
       Dependentes: (nenhum)

 SETOR: TI (Código: TI-001) - Total: 2 funcionário(s)
 --------------------------------------------------
   > Roberto Almeida Junior | Matrícula: MAT-2000 | Nasc: 20/07/1985
       Dependentes:
         - Clara Almeida (10/03/2015)
   > Thiago Lima | Matrícula: MAT-1005 | Nasc: 24/02/1964
       Dependentes: (nenhum)
```
