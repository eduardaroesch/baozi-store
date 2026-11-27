# API REST Baozi Store

Este projeto é uma API REST desenvolvida para a disciplina Desenvolvimento Web Back-End do Uninter. Ela permite cadastrar, listar, consultar por ID e excluir clientes, produtos e pedidos de uma loja fictícia de pão chinês.

## Tecnologias

- Java 17
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL 8
- Maven
- Postman, para testes

## Pré-requisitos

- JDK 17 instalado
- MySQL em execução na porta 3306
- Eclipse IDE ou outra IDE compatível com projetos Maven

## Configuração

1. Copie o arquivo src/main/resources/application.properties.example e renomeie a cópia para application.properties.
2. Abra o arquivo e substitua SUA_SENHA_AQUI pela senha do seu usuário root do MySQL.
3. O banco baozi_store é criado automaticamente na primeira execução.

## Como executar

1. Importe o projeto na IDE como projeto Maven existente.
2. Execute a classe BaoziStoreApplication como aplicação Java.
3. A API ficará disponível em http://localhost:8080.

## Endpoints

- /clientes: POST, GET, GET por ID e DELETE
- /produtos: POST, GET, GET por ID e DELETE
- /pedidos: POST, GET, GET por ID e DELETE

A especificação completa, com campos e códigos de resposta, está no documento do trabalho.

## Autora

Eduarda Roesch da Silva, RU 4371718.
