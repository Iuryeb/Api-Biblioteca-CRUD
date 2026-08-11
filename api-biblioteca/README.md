# 📚 Biblioteca API - Sistema de Empréstimos

API REST desenvolvida em Java com Spring Boot para gerenciamento de empréstimos de livros em uma biblioteca. Projeto construído como parte do meu portfólio, aplicando conceitos de CRUD, regras de negócio, testes automatizados, containerização com Docker e boas práticas de arquitetura em camadas.

> 📌 *Este projeto foi desenvolvido com apoio de estudos práticos (cursos de API REST e Docker) e consolidado com ajuda de IA para revisão de código, explicação de conceitos e debugging — todo o código foi escrito por mim.*

---

## 🚀 Funcionalidades

- **CRUD completo** de Autores, Usuários e Livros
- **Gestão de Empréstimos** com regras de negócio reais:
  - ✅ Usuário só pode ter até **3 empréstimos ativos** simultaneamente
  - ✅ Controle automático de **estoque** (decrementa no empréstimo, incrementa na devolução)
  - ✅ Validação de **compatibilidade de idade** entre usuário e livro
- **Devolução de empréstimos**, com atualização automática de status e estoque
- **Reposição de estoque** de livros via endpoint dedicado
- **Tratamento de erros centralizado**, com mensagens claras e códigos HTTP apropriados
- **Validação de dados de entrada** (Bean Validation), rejeitando dados inválidos antes das regras de negócio
- **Documentação automática** da API via Swagger/OpenAPI

---

## 🛠️ Tecnologias utilizadas

- **Java 21**
- **Spring Boot 4**
- **Spring Data JPA** (Hibernate)
- **MySQL** (via Docker)
- **Docker & Docker Compose**
- **Lombok**
- **Bean Validation**
- **SpringDoc OpenAPI** (Swagger)
- **JUnit 5 + Mockito** (testes unitários)
- **Testcontainers** (testes de integração com banco real)
- **Maven**

---

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas, separando responsabilidades:

```
Controller  →  Service  →  Repository  →  Banco de Dados
```

- **Controller**: recebe requisições HTTP e delega para o Service
- **Service**: concentra as regras de negócio e validações
- **Repository**: interfaces do Spring Data JPA para acesso ao banco
- **Domain**: entidades JPA que representam o modelo de dados
- **Exception**: exceções customizadas e tratamento centralizado de erros

### Modelo de dados

- **Autor** → possui vários Livros
- **Livro** → pertence a um Autor, referenciado em Empréstimos
- **Usuário** → referenciado em Empréstimos
- **Empréstimo** → conecta um Livro e um Usuário, com datas, valor e status (`ATIVO`, `DEVOLVIDO`, `ATRASADO`)

---

## ▶️ Como rodar o projeto

### Pré-requisitos
- Java 21
- Maven
- Docker e Docker Desktop

### Passo a passo

1. Clone o repositório
```bash
git clone <url-do-repositorio>
cd api-biblioteca
```

2. Suba o banco de dados MySQL com Docker Compose
```bash
docker compose up -d
```

3. Rode a aplicação
```bash
./mvnw spring-boot:run
```

4. Acesse a documentação interativa da API (Swagger)
```
http://localhost:8080/swagger-ui.html
```

### Rodando os testes

```bash
./mvnw clean test
```

> Os testes de integração usam **Testcontainers**, que sobe um container MySQL real automaticamente — é necessário ter o Docker rodando.

---

## 📮 Principais endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/autores` | Cadastra um autor |
| `GET` | `/autores` | Lista todos os autores |
| `GET` | `/autores/{id}` | Busca autor por id |
| `DELETE` | `/autores/{id}` | Remove um autor |
| `POST` | `/usuarios` | Cadastra um usuário |
| `GET` | `/usuarios` | Lista todos os usuários |
| `POST` | `/livros` | Cadastra um livro |
| `PUT` | `/livros/{id}` | Atualiza os dados de um livro |
| `PATCH` | `/livros/{id}/estoque` | Adiciona unidades ao estoque |
| `POST` | `/emprestimos` | Realiza um empréstimo (valida as regras de negócio) |
| `PUT` | `/emprestimos/{id}/devolver` | Registra a devolução de um empréstimo |
| `GET` | `/emprestimos` | Lista todos os empréstimos |

A lista completa de endpoints, com exemplos de requisição e resposta, está disponível no Swagger.

---

## 🖼️ Prints da aplicação

**Visão geral da API, documentada automaticamente via Swagger:**

![Visão geral dos controllers](./docs/img/01-visao-geral.png)

**Endpoints do recurso Livro, incluindo o endpoint customizado de reposição de estoque:**

![Endpoints do livro-controller](./docs/img/02-livro-endpoints.png)

**Bean Validation bloqueando dados inválidos antes de chegar nas regras de negócio:**

![Erro de validação](./docs/img/03-validacao.png)

**Cadastro de livro realizado com sucesso:**

![Cadastro de livro com sucesso](./docs/img/04-cadastro-sucesso.png)

---

## 🧠 Aprendizados

Esse projeto foi minha forma de consolidar, na prática, o que aprendi nos cursos de API REST e Docker. Alguns pontos que valeram a pena registrar:

- **Separação de camadas de verdade**: entender na prática por que o Controller não deveria conter regras de negócio, e como isso facilita testar e manter o código.
- **Debugging de problemas sutis**: enfrentei desde imports errados entre bibliotecas com nomes de classe iguais (`@RequestBody` do Swagger vs. do Spring) até configuração de `JAVA_HOME`, containers Docker não subindo, e conflitos de porta — cada erro virou aprendizado sobre como o Spring Boot funciona por baixo dos panos.
- **Testes em camadas diferentes**: usar Mockito para isolar a lógica de negócio sem depender de banco, e Testcontainers para validar queries customizadas contra um banco real, entendendo quando cada abordagem faz mais sentido.
- **Tratamento de erros como parte do design da API**: perceber que devolver um `500` genérico é bem pior pra quem consome a API do que um `400`/`404` com mensagem clara — e como um `@RestControllerAdvice` centraliza isso de forma limpa.
- **Regras de negócio nem sempre são só `if`s soltos**: pensar em onde cada validação deveria morar (Service vs. Bean Validation vs. banco) foi um exercício de design tão importante quanto escrever o código em si.

---

## 📄 Licença

Este projeto é livre para fins de estudo e portfólio.
