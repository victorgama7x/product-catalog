# 1. Catalogo de produtos

### Objetivo

Implementar uma aplicação web full stack simples, porém completa, que permita a exibição de uma lista de produtos com suporte a paginação no backend e navegação interativa no frontend. O projeto serve como prática para integração entre Spring Boot (Java) no backend e HTML + JavaScript puro no frontend.

## Tecnologias utilizadas

- **_Linguagens:_** Java 21, HTML e JavaScript (ES6+).

- **_Banco de dados:_** PostgreSQL

- **_Frameworks e Dependências_**
  - **_Backend:_** Spring Boot 3.5.11, Spring Data JPA, Flyway, PostgreSQL Driver e Spring DevTools.

  - **_Frontend:_** HTML, JavaScript (ES6+)

## Pré-requisitos

- [Docker](https://docs.docker.com/desktop/)
- [GIT](https://git-scm.com/)

## Como Executar

1. clone o projeto e acessa a pasta:

   ```bash
   git clone https://github.com/product-catalog/
   cd product-catalog
   ```

2. rode o projeto:
   ```bash
   Docker Compose up -d
   ```

## Como utilizar

- Acesse a rota `localhost:8080/` via navegador

## Arquitetura da solução

O projeto segue a arquitetura em camadas do Spring, separando responsabilidades em camadas distintas: Controller, Service, Repository, Model e DTO. Cada camada possui funções específicas, garantindo clareza, manutenibilidade e facilidade de escalabilidade, além de promover separação de preocupações e reuso de código.

### Estrutura de diretórios

- **controller/**

  Camada responsável por receber e gerenciar as requisições HTTP, chamando os serviços adequados e retornando as respostas ao cliente.

- **service/**

  Contém a lógica de negócio do sistema, coordenando operações entre os repositórios e preparando os dados para a camada de apresentação.

- **repository/**

  Responsável pela interação com a base de dados, incluindo consultas, persistência e manipulação de entidades.

- **model/**

  Define as entidades e objetos de domínio que representam os dados principais da aplicação.

- **dto/**

  Objetos de transferência de dados usados para transportar informações entre camadas, isolando a representação interna das entidades.

- **db/migration**

  Contém scripts de versionamento do banco de dados, como criação de tabelas, alterações de schema e dados iniciais, garantindo que o banco esteja sempre sincronizado com a versão da aplicação.

- **static/**

  Arquivos estáticos HTML e JavaScript, usados para a camada de apresentação quando a aplicação serve conteúdo web diretamente.

### Origem do desafio

O desafio que originou este projeto foi retirado do site [Matheus Leandro](https://www.matheusleandro.com.br/desafios/desafio-full-stack-com-paginacao), com o objetivo de praticar a integração entre Spring Boot e front-end web.
