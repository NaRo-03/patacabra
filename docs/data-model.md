# Data model

Patacabra stores the data of a motorcycle dealership with its own workshop: the motorcycle catalog and stock, customers, sales and accessories. The schema is defined by the Flyway
migrations in `backend/src/main/resources/db/migration`, which are the source of truth.

## Entity-relationship diagram

```mermaid
erDiagram
    MOTORCYCLE_MODELS ||--o{ MOTORCYCLES : "has units"
    CUSTOMERS |o--o{ MOTORCYCLES : "owns"
    CUSTOMERS ||--o{ SALES : "makes"
    MOTORCYCLES ||--o| SALES : "is sold in"
    SALES ||--o{ SALE_LINES : "contains"
    ACCESSORIES ||--o{ SALE_LINES : "appears in"

    MOTORCYCLE_MODELS {
        bigint id PK
        varchar brand UK "unique with name"
        varchar name UK "unique with brand"
        int displacement
        varchar type "NAKED, TRAIL, SCOOTER, SPORT, CUSTOM, OTHER"
        numeric recommended_price "nullable"
    }

    MOTORCYCLES {
        bigint id PK
        varchar vin UK
        bigint model_id FK
        varchar color
        int manufacture_year
        int mileage
        varchar condition "NEW, USED"
        numeric price
        varchar status "IN_STOCK, RESERVED, SOLD"
        bigint owner_id FK "nullable"
    }

    CUSTOMERS {
        bigint id PK
        varchar dni UK
        varchar first_name
        varchar last_name
        varchar email
        varchar phone
        varchar address
    }

    SALES {
        bigint id PK
        date sale_date
        numeric final_price
        varchar payment_method "CASH, FINANCING, CARD"
        bigint customer_id FK
        bigint motorcycle_id FK, UK
    }

    SALE_LINES {
        bigint id PK
        bigint sale_id FK
        bigint accessory_id FK
        int quantity
        numeric unit_price
    }

    ACCESSORIES {
        bigint id PK
        varchar name
        varchar category
        numeric price
        int stock
    }
```

## Entities

- **motorcycle_models**: the catalog. Brand, name, displacement and type are stored once per model and shared by all its units.
- **motorcycles**: physical units, identified by their VIN. Each one belongs to a model and may have an owner.
- **customers**: people who buy motorcycles or bring them to the workshop, identified by their DNI.
- **sales**: the sale of one motorcycle to one customer and accessories.
- **sale_lines**: accessories included in a sale. They resolve the N:M relationship between sales and accessories.
- **accessories**: products sold separately or with a motorcycle: helmets, gloves, luggage, modifications...

## Business rules

### Uniqueness

- A **DNI** identifies a single customer.
- A **VIN** identifies a single motorcycle.
- A **motorcycle is sold at most once**: `motorcycle_id` is unique in `sales`, which makes the relationship 1:1.
- The catalog has **no duplicate models**: brand and name are unique together.

### Allowed values

Enum columns are stored as text and restricted with `CHECK` constraints, so invalid values are rejected even if data is inserted with plain SQL:

| Column | Values |
| --- | --- |
| `motorcycle_models.type` | `NAKED`, `TRAIL`, `SCOOTER`, `SPORT`, `CUSTOM`, `OTHER` |
| `motorcycles.condition` | `NEW`, `USED` |
| `motorcycles.status` | `IN_STOCK`, `RESERVED`, `SOLD` |
| `sales.payment_method` | `CASH`, `FINANCING`, `CARD` |

### Ownership

`motorcycles.owner_id` is empty while a motorcycle is for sale. It is set when a customer buys it, or when a customer brings a motorcycle bought elsewhere to the workshop.

### Prices

There are three different prices, and each one has its own meaning:

| Price | Meaning |
| --- | --- |
| `motorcycle_models.recommended_price` | Manufacturer's list price, the same for every unit of the model. Optional |
| `motorcycles.price` | Asking price for this specific unit. A used motorcycle may cost less than the list price |
| `sales.final_price` | Price actually paid after negotiation |

`sale_lines.unit_price` stores the accessory price at the moment of the sale, so old sales keep their original amounts if the accessory price changes later.

All amounts are `NUMERIC(10, 2)`, mapped to `BigDecimal` in Java.

### Validation

Besides the database constraints, entities are validated with Bean Validation before being saved: required fields, lengths, positive amounts, VIN format and DNI control letter (`@ValidDni`).

## Design decisions

- [0001 — Use BigDecimal for money](decisions/0001-use-bigdecimal-for-money.md)
- [0002 — Split Motorcycle into MotorcycleModel and Motorcycle](decisions/0002-split-motorcycle-model.md)
- [0003 — Enums in their own files](decisions/0003-enums-in-their-own-files.md)

## Naming conventions

- Tables in plural snake_case: `motorcycle_models`, `sale_lines`.
- Foreign key columns: `<entity>_id`.
- Constraints and indexes:

| Type | Format | Example |
| --- | --- | --- |
| Primary key | `pk_<table>` | `pk_sales` |
| Foreign key | `fk_<table>_<reference>` | `fk_sales_customer` |
| Unique | `uq_<table>_<columns>` | `uq_customers_dni` |
| Check | `ck_<table>_<column>` | `ck_sales_payment_method` |
| Index | `idx_<table>_<column>` | `idx_sales_customer_id` |

Every foreign key column that is not unique has its own index, since PostgreSQL does not create them automatically.