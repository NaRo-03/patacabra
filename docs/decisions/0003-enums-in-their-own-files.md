# 0003 — Enums in their own files

Date: 2026-12-08

## Context
Enums were declared inside the entity that used them (`Motorcycle.MotorcycleType`, `Sale.PaymentMethod`). After splitting `MotorcycleModel` from `Motorcycle`, the type moved to another entity, and having some enums nested and others not made the rule unclear.

## Decision
Every enum is declared in its own file in the `model` package, even if only one entity uses it today.

## Consequences
- One simple rule for all enums, including the ones still to come (`MotorcycleStatus`).
- Enums can be used from DTOs, controllers, repositories and tests without qualifying them with their entity name.
- Moving a field between entities no longer forces moving its enum.