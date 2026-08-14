# Liverpool Order Management

REST API for managing users and searching orders and products for Liverpool's
digital and physical sales channels.

The application stores user information in MongoDB and obtains orders and
product details from the provided MockAPI services.

## Main features

- Create, retrieve, list and update users.
- Associate users with external orders through `userId`.
- Return each user's order references in the `orders` field.
- Search orders by `orderRef`, estimated delivery date (`orderStatus`) and
  `storeName`.
- Search products by `displayName` using normalized type-ahead matching.
- OpenAPI documentation through Swagger UI.
- Unit tests for application services and search rules.

## Architecture

The project follows a pragmatic ports-and-adapters architecture:

```mermaid
flowchart TD
    REST[REST controllers] --> IN[Input ports]
    IN --> APP[Application services]
    APP --> OUT[Output ports]
    OUT --> MONGO[MongoDB adapter]
    OUT --> MOCK[MockAPI adapters]
```

The domain and application layers do not depend on Spring MVC, MongoDB or the
external HTTP implementation. Spring configuration and technical adapters are
kept in the infrastructure layer.

## Technologies

- Java 21 or later
- Spring Boot 4
- Spring Web
- Spring Data MongoDB
- MongoDB
- Springdoc OpenAPI / Swagger UI
- Maven
- JUnit 5 and Mockito
- Checkstyle

## External services

| Resource | URL |
| --- | --- |
| Orders | `https://6994a4eab081bc23e9c0f61e.mockapi.io/api/v1/pedidos` |
| Items | `https://6994a4eab081bc23e9c0f61e.mockapi.io/api/v1/items` |

The base URL is configurable through `MOCK_API_BASE_URL`.

## Prerequisites

- Java 21
- Docker and Docker Compose
- Maven 3.9+, or the included Maven Wrapper

## Running locally

Start MongoDB:

```bash
docker compose up -d mongodb
```

Check its status:

```bash
docker compose ps
```

Run the application with the local profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

If the project does not include Maven Wrapper:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

The API will be available at:

```text
http://localhost:8080
```

MongoDB creates the `order_management` database and the `users` collection when
the first user is persisted.

### Local MongoDB connection

| Property | Value |
| --- | --- |
| Host | `localhost` |
| Port | `27017` |
| Database | `order_management` |
| Username | `admin` |
| Password | `admin123` |
| Authentication database | `admin` |

Connection URI:

```text
mongodb://admin:admin123@localhost:27017/order_management?authSource=admin
```

These credentials are intended only for local development.

## Configuration profiles

| Profile | File | Purpose |
| --- | --- | --- |
| Default/local | `application-local.properties` | Application on the host and MongoDB in Docker |
| Test | `application-test.properties` | Tests using the isolated `order_management_test` database |
| Container | `application-container.properties` | Application and MongoDB on the same Docker network |

Activate a profile with:

```bash
export SPRING_PROFILES_ACTIVE=local
```

All important values can be overridden without modifying the repository:

```bash
export MONGODB_URI='mongodb://user:password@host:27017/order_management?authSource=admin'
export MOCK_API_BASE_URL='https://6994a4eab081bc23e9c0f61e.mockapi.io/api/v1'
```

Do not commit production or cloud credentials.

## API documentation

With the application running:

| Format | URL |
| --- | --- |
| Swagger UI | `http://localhost:8080/swagger-ui.html` |
| OpenAPI JSON | `http://localhost:8080/v3/api-docs` |
| OpenAPI YAML | `http://localhost:8080/v3/api-docs.yaml` |

## Endpoints

### Users

| Method  | Endpoint | Description |
|---------| --- | --- |
| `POST`  | `/api/v1/users` | Create a user |
| `GET`   | `/api/v1/users` | List users |
| `GET`   | `/api/v1/users/{userId}` | Retrieve a user |
| `PATCH` | `/api/v1/users/{userId}` | Update a user |

Create a user:

```bash
curl --request POST \
  --url http://localhost:8080/api/v1/users \
  --header 'Content-Type: application/json' \
  --data '{
    "userId": "93a5c099-3bbe-4718-8a0a-2e1bae0e08c8",
    "name": "Juan",
    "paternalSurname": "PÃ©rez",
    "maternalSurname": "GarcÃ­a",
    "email": "juan.perez@example.com",
    "deliveryAddress": {
      "address": "Avenida Reforma 123, Puebla, Puebla, C.P. 72000"
    }
  }'
```

Example response:

```json
{
  "userId": "93a5c099-3bbe-4718-8a0a-2e1bae0e08c8",
  "name": "Juan",
  "paternalSurname": "PÃ©rez",
  "maternalSurname": "GarcÃ­a",
  "email": "juan.perez@example.com",
  "deliveryAddress": {
    "address": "Avenida Reforma 123, Puebla, Puebla, C.P. 72000"
  },
  "orders": [
    "20251208711600070401"
  ]
}
```

Update a user:

```bash
curl --request PUT \
  --url http://localhost:8080/api/v1/users/93a5c099-3bbe-4718-8a0a-2e1bae0e08c8 \
  --header 'Content-Type: application/json' \
  --data '{
    "name": "Juan Carlos",
    "paternalSurname": "PÃ©rez",
    "maternalSurname": "GarcÃ­a",
    "email": "juan.carlos@example.com",
    "deliveryAddress": {
      "address": "Avenida JuÃ¡rez 200, Puebla, Puebla, C.P. 72000"
    }
  }'
```

### Orders

```bash
curl 'http://localhost:8080/api/v1/orders/search?text=202512087116&searchField=ORDER_REF'
```

```bash
curl 'http://localhost:8080/api/v1/orders/search?text=2025-12-06&searchField=ORDER_STATUS'
```

```bash
curl 'http://localhost:8080/api/v1/orders/search?text=Angelopolis&searchField=STORE_NAME'
```

Supported fields:
- `ORDER_REF`
- `ORDER_STATUS`
- `STORE_NAME`

`ORDER_STATUS` is mapped to an estimated delivery date and must use the
`yyyy-MM-dd` format. Dates and order references are not compared using fuzzy
matching.

### Items

```bash
curl 'http://localhost:8080/api/v1/items?displayName=Laptop'
```

The item search ignores capitalization, accents and punctuation and allows a
limited number of spelling changes for sufficiently long tokens.

## Search rules

- Query tokens use AND semantics: every query token must match a candidate
  token.
- Candidate names may contain additional words.
- Numeric tokens use exact prefix matching and never use edit distance.
- Text tokens up to three characters use prefix matching.
- Longer text tokens allow a limited Damerau-Levenshtein distance.
- `orderRef` uses numeric prefix matching.
- Estimated delivery dates use exact ISO date matching.

## Running tests

Unit tests mock the application output ports and do not require MongoDB:

```bash
./mvnw test
```

For integration tests using the `test` profile, start the local MongoDB
container first:

```bash
docker compose up -d mongodb
./mvnw test -Dspring.profiles.active=test
```

The test profile uses the separate `order_management_test` database. Tests
should remove only the documents they create.

## Code style

Run all verification tasks, including Checkstyle and tests:

```bash
./mvnw verify
```

## Stopping the local environment

Stop MongoDB while preserving its data:

```bash
docker compose down
```

Delete the containers and the MongoDB volume:

```bash
docker compose down -v
```

The second command permanently removes the local database contents.

## Design decisions

- `userId` is used as the MongoDB document identifier because it is the key
  shared with the external order service.
- External order and item identifiers are stored as strings to avoid numeric
  overflow and preserve their original representation.
- External `orderStatus` is represented as `estimatedDeliveryDate` in the
  domain because the supplied value is an ISO date rather than a status name.
- HTTP concerns and MongoDB annotations remain in infrastructure adapters.
- Application services depend on ports rather than Spring Data repositories or
  HTTP clients.
