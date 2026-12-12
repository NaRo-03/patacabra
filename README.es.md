# Patacabra

Sistema de gestión para un concesionario y taller de motos.

[![CI](https://github.com/NaRo-03/patacabra/actions/workflows/ci.yml/badge.svg)](https://github.com/NaRo-03/patacabra/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-blue)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

[English version](README.md)

## Sobre el proyecto

Patacabra es un sistema de gestión para un concesionario de motos con taller de reparación propio.
Está pensado para cubrir el día a día del negocio: el catálogo y el stock de motos, la ficha de
clientes, las ventas con accesorios y las órdenes de reparación.

El proyecto nació como un trabajo de Acceso a Datos durante el segundo curso de DAM. Ahora lo estoy
ampliando hasta convertirlo en una aplicación completa y funcional, siguiendo las prácticas de un
equipo de desarrollo real: issues, pull requests, revisión de código, tests automatizados y versiones
publicadas.

## Funcionalidades

### Disponibles

- Modelo de datos del concesionario: catálogo y unidades de motos, clientes, ventas y accesorios
- Persistencia con Spring Data JPA sobre PostgreSQL, con el esquema versionado mediante migraciones de Flyway
- Validación con Bean Validation, incluida una comprobación propia de la letra del DNI
- Base de datos local con Docker Compose, configurada mediante variables de entorno
- Integración continua con GitHub Actions: compilación y tests en cada pull request

### Previstas

- Catálogo de motos con filtros por marca, tipo y precio
- Ventas con accesorios, actualización automática del stock y precios guardados en el momento de la venta para la facturación
- Órdenes de reparación con su flujo completo: recibida, en reparación, esperando pieza, terminada y entregada
- Comprobación del stock de recambios antes de poder cerrar una reparación
- Historial del cliente: compras y reparaciones en un mismo lugar
- Informes: accesorios más vendidos y facturación mensual
- Roles de usuario para recepción, mecánicos y administración
- Panel web desarrollado con Angular

## Tecnologías

| Capa | Tecnología |
| --- | --- |
| Backend | Java 25, Spring Boot 4.1, Spring Data JPA (Hibernate) |
| Base de datos | PostgreSQL 18 (Docker), H2 para los tests |
| Compilación | Maven (wrapper incluido) |
| Frontend | Angular (previsto) |

## Puesta en marcha

### Requisitos

- JDK 25
- Docker Desktop
- Git

### Ejecutar en local

```bash
git clone https://github.com/NaRo-03/patacabra.git
cd patacabra
cp .env.example .env        # después, define POSTGRES_PASSWORD
docker compose up -d        # arranca PostgreSQL
cd backend
./mvnw spring-boot:run
```

### Ejecutar los tests

```bash
cd backend
./mvnw test
```

Los tests usan una base de datos H2 en memoria, así que no hace falta Docker para ejecutarlos.

### Migraciones de base de datos

El esquema de la base de datos se gestiona con [Flyway](https://flywaydb.org/). Las migraciones
están en `backend/src/main/resources/db/migration` y se ejecutan automáticamente al arrancar
la aplicación.

- Cada cambio en el esquema va en un archivo nuevo: `V<número>__<descripción>.sql`
- Una migración que ya se ha aplicado no se modifica nunca

Para reiniciar la base de datos local y ejecutar todas las migraciones desde cero:

```bash
docker compose down -v
docker compose up -d
```

## Estructura del proyecto

```
patacabra/
├── backend/             Aplicación Spring Boot
├── docs/                Modelo de datos y decisiones de diseño
├── docker-compose.yml   PostgreSQL en local
└── .env.example         Plantilla de variables de entorno
```

Consulta el [modelo de datos](docs/data-model.md) para ver el esquema de la base de datos y las reglas de negocio.

## Hoja de ruta

- [x] **v0.1** Configuración del proyecto: flujo de trabajo con Git, PostgreSQL con Docker
- [x] **v0.2** Modelo de datos: refactorización, migraciones con Flyway, CI
- [ ] **v0.3** API REST del concesionario
- [ ] **v0.4** Taller: órdenes de reparación y recambios
- [ ] **v0.5** Consultas e informes
- [ ] **v0.6** Autenticación y roles
- [ ] **v1.0** Frontend con Angular

## Autor

**Jose Ignacio Robles Botella** · [LinkedIn](https://www.linkedin.com/in/nacho-robles/)

Proyecto personal desarrollado durante el segundo curso de Desarrollo de Aplicaciones Multiplataforma (DAM).

## Licencia

MIT. Consulta el archivo [LICENSE](LICENSE).