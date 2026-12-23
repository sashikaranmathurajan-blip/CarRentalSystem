# Car Rental System

Coursework project for 5COSC019C Object Oriented Programming.

## Allocation

- Domain 2: Car Rental
- Variant B: mileage allowance and excess charge
- Student ID allocation suffix: 52

## Run

Requires Java 17 or later. The Maven wrapper is included, so Maven does not need to be installed separately.

```powershell
./mvnw.cmd spring-boot:run
```

When the API endpoints are added, Swagger UI will be available at `http://localhost:8080/swagger-ui.html`.

## Current stage

Initial Spring Boot application scaffold. The code is split into simple layers:

- `model` — the domain classes (`Customer`, `Vehicle`, and related classes)
- `repository` — interfaces and in-memory storage
- `service` — rental rules and calculations
- `controller` — REST endpoints
- `exception` — application errors and the global error handler
- `config` — Spring beans and selectable pricing rules

Classes will be added to these packages as the project is built. Domain models, endpoints, business rules, and tests are not implemented yet.
