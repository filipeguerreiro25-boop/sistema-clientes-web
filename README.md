# Sistema de Clientes Web

Sistema web desenvolvido em Java com Spring Boot para gerenciamento de clientes.

## Funcionalidades

* Cadastro de clientes
* Listagem de clientes
* Exclusão de clientes
* Persistência de dados em banco MySQL
* Interface web utilizando Thymeleaf

## Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring MVC
* Spring Data JPA
* Thymeleaf
* MySQL
* Maven
* HTML5
* CSS3

## Estrutura do Projeto

* Controller: gerenciamento das requisições
* Service: regras de negócio
* Repository: acesso aos dados
* Model: entidades do sistema
* Templates: páginas HTML com Thymeleaf

## Banco de Dados

Banco utilizado:

```sql
CREATE DATABASE sistemaclientes;
```

Configuração no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sistemaclientes
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
```

## Como Executar

1. Clonar o repositório
2. Criar o banco de dados MySQL
3. Configurar usuário e senha do banco
4. Executar a aplicação Spring Boot
5. Acessar:

http://localhost:8080

## Funcionalidades Implementadas

* Página inicial
* Cadastro de clientes
* Listagem de clientes
* Exclusão de clientes
* Integração com banco de dados MySQL

## Autor

Filipe Guerreiro

Projeto desenvolvido para o Projeto Integrador do Curso Técnico em Desenvolvimento de Sistemas.
