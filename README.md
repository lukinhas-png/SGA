# Sistema de Gestão Acadêmica (SGA)

Projeto Java 17 com arquitetura em camadas para gestão de alunos, professores, disciplinas e matrículas.

## Estrutura

- `controller`: orquestra chamadas de entrada
- `service`: regras de negócio
- `repository`: contratos e implementações JDBC
- `model`: entidades de domínio
- `dto`: objetos de transporte
- `exception`: exceções customizadas
- `config`: conexão e transação

## Requisitos atendidos

- CRUD de aluno (incluindo consulta por RA)
- Cadastro/atualização de professor
- Cadastro/atualização de disciplina com associação ao professor
- Matrícula e cancelamento com validação de duplicidade e limite de vagas
- Persistência relacional via JDBC
- Tratamento de exceções por camada
- Testes unitários com JUnit 5

## Executar testes

```bash
mvn test
```

## Banco de dados

- Configurações em `src/main/resources/application.properties`
- Script SQL em `src/main/resources/schema.sql`

## UML e DER

- `docs/uml-classe.puml`
- `docs/der.puml`
