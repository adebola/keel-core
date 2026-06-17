# ADR-0010: Multi-tenant schema migration

## Status
Proposed (stub - to be completed alongside C2)

## Context
Schema-per-tenant (ADR-0003) means each tenant has its own schema with all module
tables. Module migrations are owned by each module (`ledger` ships `ledger_*`).
Two problems: provisioning a new tenant must run the *union* of all module
migrations into a fresh schema; and a new module migration must roll across
*every* existing tenant schema.

## Decision (lean, to be ratified)
Each module publishes its Flyway migrations as a versioned resource. A
provisioning component aggregates them and applies them to new schemas; a
migration-runner (in tenant-admin-app, or a dedicated job) rolls new migrations
across existing tenant schemas. Provisioning is idempotent and compensating.

## Consequences
TBD - flesh out with the C2 ledger migration.
