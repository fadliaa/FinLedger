# FinLedger

A modular Java personal finance, banking, and analytics engine built incrementally with clean OOP design, generics, functional streams, custom algorithms, persistence, and a rule-evaluation AST.

## Architecture Roadmap
- **v0.1** — Exact-cents `Money` value type & core `BankAccount` operations
- **v0.2** — Null-safe array ledger, linear search & Insertion Sort
- **v0.3** — Dynamic transaction history, Undo `Stack` (LIFO) & Scheduled Payment `Queue` (FIFO)
- **v0.4** — Encapsulated account hierarchy, interfaces & polymorphic monthly cycle engine
- **v0.5** — Generic `InMemoryRepository<ID, T>`, immutable `Transaction` records, `HashMap` indexing & custom domain exceptions
- **v0.6** — Enums, sealed `LedgerEvent` hierarchy, custom `Iterable` statement & Stream analytics engine
- **v0.7** — Hashing-based deduplication, custom generic Mergesort & CSV persistence
- **v0.8 – v1.0** — Gradle migration, JSON serialization, Regex validators & AST-backed budget rule engine

## Requirements
- JDK 23+
- IntelliJ IDEA
