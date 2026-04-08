Atividade da disciplina de POO2 do curso de Sistemas de Informação do IFG

# Projeto DAO com JDBC em Java

## Explicação do projeto

Este projeto implementa um CRUD completo da entidade `Disciplina` utilizando o padrão DAO (Data Access Object) com JDBC puro. A aplicação foi organizada em camadas para separar a entidade de domínio, a abstração de acesso a dados, a implementação SQL e a infraestrutura de conexão com banco de dados.

O objetivo é demonstrar boas práticas de orientação a objetos, encapsulamento do acesso ao banco e código limpo em Java, sem uso de frameworks.

## Estrutura de pastas

```text
src/
├── application/
│   └── Program.java
├── db/
│   ├── DB.java
│   ├── DBException.java
│   └── DbIntegrityException.java
└── model/
    ├── dao/
    │   └── DisciplinaDAO.java
    ├── dao/impl/
    │   └── DisciplinaDAOImpl.java
    └── entities/
        └── Disciplina.java

database/
└── create_disciplina.sql

db.properties
README.md
```

## Explicação do padrão DAO utilizado

O padrão DAO foi utilizado para desacoplar a lógica de acesso ao banco da lógica da aplicação.

- `Disciplina`: representa a entidade de domínio.
- `DisciplinaDAO`: define o contrato com as operações de persistência.
- `DisciplinaDAOImpl`: contém a implementação concreta usando JDBC e SQL real.
- `DB`: centraliza a criação e o fechamento da conexão, além do carregamento das configurações.
- `Program`: executa testes das operações CRUD sem acessar SQL diretamente.

Essa abordagem facilita manutenção, testes, organização do código e evolução futura da aplicação.

## Decisões de arquitetura

- Separação por pacotes seguindo responsabilidade única.
- Uso de interface para permitir troca da implementação DAO sem afetar a camada de aplicação.
- Centralização da conexão no pacote `db` para evitar duplicação de código JDBC.
- Uso de `PreparedStatement` em todas as consultas para maior segurança e clareza.
- Uso de `try-with-resources` nos recursos JDBC para garantir fechamento adequado.

## Tecnologias usadas

- Java
- JDBC
- MySQL
- SQL

## Como executar o projeto

1. Crie o banco executando o script `database/create_disciplina.sql`.
2. Ajuste o arquivo `db.properties` com usuário, senha, URL e driver do seu ambiente.
3. Adicione o driver JDBC do MySQL ao projeto.
4. Compile os arquivos Java.
5. Execute a classe `application.Program`.

### Exemplo de compilação

```bash
javac -d bin src/db/*.java src/model/entities/*.java src/model/dao/*.java src/model/dao/impl/*.java src/application/*.java
```

### Exemplo de execução

```bash
java -cp "bin:lib/mysql-connector-j-9.2.0.jar" application.Program
```

Observação: em Windows, troque `:` por `;` no classpath.

## Exemplo de uso

Ao executar `Program.java`, a aplicação testa automaticamente:

- `insert`
- `update`
- `findById`
- `findAll`
- `deleteById`

Saída esperada aproximada:

```text
=== TESTE INSERT ===
Disciplina inserida com ID: 1

=== TESTE UPDATE ===
Disciplina atualizada: Disciplina{idDisciplina=1, nomeDisciplina='POO com JDBC', cargaHoraria=96}

=== TESTE FINDBYID ===
Resultado findById: Disciplina{idDisciplina=1, nomeDisciplina='POO com JDBC', cargaHoraria=96}

=== TESTE FINDALL ===
Disciplina{idDisciplina=1, nomeDisciplina='POO com JDBC', cargaHoraria=96}

=== TESTE DELETEBYID ===
Disciplina removida com sucesso. ID: 1
```

## Script do banco de dados

```sql
CREATE DATABASE IF NOT EXISTS poo2_dao;

USE poo2_dao;

CREATE TABLE IF NOT EXISTS disciplina (
    id_disciplina INT NOT NULL AUTO_INCREMENT,
    nome_disciplina VARCHAR(60) NOT NULL,
    carga_horaria INT NOT NULL,
    PRIMARY KEY (id_disciplina)
);
```

## Boas práticas aplicadas

- Aplicação do padrão DAO para separação de responsabilidades.
- Encapsulamento da conexão com banco em classe utilitária.
- Uso de exceções específicas para infraestrutura de dados.
- Uso de `PreparedStatement` para evitar concatenação de SQL.
- Uso de `try-with-resources` para fechamento automático de recursos.
- Organização em pacotes conforme responsabilidade.
- Implementação de `equals`, `hashCode` e `toString` na entidade.
- Código objetivo, coeso e com nomes claros.

## Observações importantes

- O projeto está configurado por padrão para MySQL.
- Para PostgreSQL, basta trocar o driver, a URL no `db.properties` e ajustar o script SQL para `SERIAL` ou `GENERATED` conforme a versão utilizada.
- O driver JDBC precisa estar disponível no classpath no momento da execução.
