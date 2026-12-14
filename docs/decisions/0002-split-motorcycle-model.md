# 0002 — Split Motorcycle into MotorcycleModel and Motorcycle

Date: 2026-12-08

## Context
Each `Motorcycle` stored its brand, model name, displacement and type. These values depend on the model, not on the physical unit, so they were repeated for every unit of the same model. A typo in one unit, such as "Yamha", would hide it from a filter by brand, and the workshop will also need a shared catalog for customers' motorcycles bought elsewhere.

## Decision
 `MotorcycleModel` is the catalog: brand, name, displacement, type and an optional recommended price. Brand and name are unique together.
- `Motorcycle` is the physical unit: VIN, model (required), color, manufacture year, mileage, condition, asking price and an optional owner (`Customer`).
- Both relationships are unidirectional (`@ManyToOne` from `Motorcycle`). Neither `MotorcycleModel` nor `Customer` keeps a list of motorcycles.

## Consequences
- Model data is stored once, so a correction in the catalog applies to all its units.
- A model must exist before a motorcycle of that model can be registered.
- The motorcycles of a model are fetched through the repository (e.g. `findByModel(...)`), not through a list in the entity. This avoids keeping both sides in sync and JSON serialization loops in the API.
- There are three different prices: the model's recommended price, the unit's asking price and the sale's final price. Each one has its own meaning.