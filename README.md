# Desafio TDD – Event City

API REST para gerenciamento de **cidades** e **eventos**, desenvolvida como desafio do curso **Java Spring Professional** da [DevSuperior](https://devsuperior.com.br). O foco do projeto é a implementação guiada por **testes de integração**: os testes já existiam e o objetivo foi escrever o código até todos eles passarem.

## Tecnologias

- Java 21
- Spring Boot 4 (Web MVC, Data JPA)
- H2 Database (banco em memória)
- JUnit 5 + MockMvc
- Maven

## Funcionalidades

| Método | Endpoint | Descrição | Respostas |
|--------|----------|-----------|-----------|
| `GET` | `/cities` | Lista todas as cidades ordenadas por nome | `200` |
| `POST` | `/cities` | Cadastra uma nova cidade | `201` |
| `DELETE` | `/cities/{id}` | Remove uma cidade | `204`, `404`, `400` (cidade com eventos vinculados) |
| `PUT` | `/events/{id}` | Atualiza um evento | `200`, `404` |

## Arquitetura

Projeto organizado em camadas:

```
controllers → services → repositories → entities
                 ↓
               DTOs
```

- **DTOs** para trafegar os dados sem expor as entidades
- **Exceções personalizadas** (`ResourceNotFoundException`, `DataBaseException`)
- **Tratamento global de erros** com `@ControllerAdvice`, devolvendo respostas padronizadas (`StandardError`)

## Testes

Testes de integração com `@SpringBootTest` e `MockMvc`, cobrindo:

- Listagem ordenada de cidades
- Inserção de cidade
- Remoção de cidade: sucesso, ID inexistente e violação de integridade
- Atualização de evento: sucesso e ID inexistente

```bash
./mvnw test
```

## Como executar

**Pré-requisito:** Java 21

```bash
git clone https://github.com/phsantosdeveloper/desafio-tdd-event-city.git
cd desafio-tdd-event-city
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.
O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`, usuário: `sa`, sem senha).

A pasta raiz inclui uma **coleção do Postman** (`Desafio TDD Event City.postman_collection.json`) para testar os endpoints.

## Autor

Desenvolvido por [phsantosdeveloper](https://github.com/phsantosdeveloper) durante os estudos de Java e Spring Boot.
