# Architecture

## Architectural Style

Pigeon is a modular monolith maintained in a single repository.

Modules are organized by responsibility rather than technical layers. Package structures remain flat until additional hierarchy is justified.

## Module Responsibilities

| Module | Responsibility |
|---|---|
| `messaging` | Channel-independent message representation. |
| `ingestion` | Message intake, validation and source authorization. |
| `routing` | Destination resolution and route selection. |
| `delivery` | Channel-specific message delivery and delivery policy enforcement. |

Address book management and destination resolution belong to `routing`.

## Domain Design

- Origins and destinations are identified internally by UUIDs.
- Messages are independent of communication channels and external providers.
- Message content is mutable to support transformations during processing.
- Message envelopes and resolved destinations are represented by records.
- Domain objects remain independent of application frameworks and persistence technologies.

## Design Conventions

- Interfaces reside within the module that owns their contract.
- Channel-specific integrations belong to `delivery`.
- Channel-specific transformations must not affect messages intended for other destinations.
- Abstractions and dependencies are introduced when justified by actual requirements.
- Code is the primary source of documentation. Architectural documentation records decisions and their rationale rather than implementation details.