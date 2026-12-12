# Patacabra

Dealership and workshop management system for motorcycles.

[![CI](https://github.com/NaRo-03/patacabra/actions/workflows/ci.yml/badge.svg)](https://github.com/NaRo-03/patacabra/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-blue)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

[Versión en español](README.es.md)

## About

Patacabra is a management system for a motorcycle dealership with its own repair workshop.
It is planned to cover all the day-to-day activities of the business: the motorcycle catalog and stock, customer records, sales with accessories, and repair orders.

The project started as a simple data access assignment during the second year of DAM. Now I am expanding and turning it into a complete functional application following the practices of a real development team with issues, pull requests, code review, automated tests and versioned releases.

## Features

### Available

- Data model for the dealership: motorcycle catalog and units, customers, sales and accessories
- Persistence with Spring Data JPA on PostgreSQL, with the schema versioned through Flyway migrations
- Validation with Bean Validation, including a custom check for the Spanish DNI control letter
- Local database with Docker Compose, configured through environment variables
- Continuous integration with GitHub Actions: build and tests on every pull request

### Planned

- Motorcycle catalog with filters by brand, type and price
- Sales with accessories, automatic stock updates and price snapshots for invoicing
- Repair orders with a full workflow: received, in repair, waiting for parts, finished, delivered
- Spare parts stock checked before a repair can be closed
- Customer history: purchases and repairs in one place
- Reports: best-selling accessories and monthly revenue
- User roles for reception, mechanics and administration
- Web dashboard built with Angular

## Tech stack

| Layer | Technology |
| --- | --- |
| Backend | Java 25, Spring Boot 4.1, Spring Data JPA (Hibernate) |
| Database | PostgreSQL 18 (Docker), H2 for tests |
| Build | Maven (wrapper included) |
| Frontend | Angular (planned) |

## Getting started

### Requirements

- JDK 25
- Docker Desktop
- Git

### Run locally

```bash
git clone https://github.com/NaRo-03/patacabra.git
cd patacabra
cp .env.example .env        # then set POSTGRES_PASSWORD
docker compose up -d        # starts PostgreSQL
cd backend
./mvnw spring-boot:run
```

### Run tests

```bash
cd backend
./mvnw test
```

Tests use an in-memory H2 database, so Docker is not needed to run them.

### Database migrations

The database schema is managed with [Flyway](https://flywaydb.org/). Migrations live in
`backend/src/main/resources/db/migration` and run automatically when the application starts.

- Every schema change goes in a new file: `V<number>__<description>.sql`
- A migration that has already been applied must never be edited

To reset your local database and run all migrations from scratch:

```bash
docker compose down -v
docker compose up -d
```

## Project structure

```
patacabra/
├── backend/             Spring Boot application
├── docs/                Data model and design decisions
├── docker-compose.yml   Local PostgreSQL
└── .env.example         Environment variables template
```

See the [data model](docs/data-model.md) for the database schema and business rules.

## Roadmap

- [x] **v0.1** Project setup: Git workflow, PostgreSQL with Docker
- [x] **v0.2** Data model: refactor, migrations with Flyway, CI
- [ ] **v0.3** Dealership REST API
- [ ] **v0.4** Workshop: repair orders and spare parts
- [ ] **v0.5** Queries and reports
- [ ] **v0.6** Authentication and roles
- [ ] **v1.0** Angular frontend

## Author

**Jose Ignacio Robles Botella** · [LinkedIn](https://www.linkedin.com/in/nacho-robles/)

Personal project developed during the 2nd year of Multiplatform Application Development (DAM).

## License

MIT. See [LICENSE](LICENSE).