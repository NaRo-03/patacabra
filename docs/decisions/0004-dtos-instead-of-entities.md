# 0004 — DTOs instead of entities in the API

Date: 14-12-2026

## Context
The REST API needs to receive and return data. Using the JPA entities directly would cause
several problems:
- Bidirectional relationships create infinite loops when converted to JSON
  (`Sale` → `Customer` → `purchases` → `Sale`...).
- Clients could send fields they must not control, such as `id` or `status`.
- Every change to the database structure would change the API, breaking its clients.
- Requests and responses often need a different shape: creating a motorcycle needs the id of
  its model, while the response shows the model's brand and name.

## Decision
- Controllers only receive and return DTOs. Entities never leave the service layer.
- DTOs are Java `record`s in the `dto` package:
  - `<Resource>Request` for input, with Bean Validation constraints, checked with `@Valid`.
  - `<Resource>Response` for output.
- Conversion between entities and DTOs is done by hand-written mappers in the `mapper`
  package, used by the services.

## Consequences
- The API only exposes what is explicitly chosen, and entities can change without breaking it.
- Invalid input is rejected with a 400 before it reaches the business logic. Entity
  constraints remain as a last line of defense before the database.
- No serialization loops, regardless of how entities are related.
- More code: every new field must be added to the entity, the DTOs and the mapper.