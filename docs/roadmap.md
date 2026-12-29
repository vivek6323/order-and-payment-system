# Roadmap

One growing enterprise system, built in learning order. Each topic becomes a
feature branch and a pull request; the README topic map links to the proof.

## Phase 1 — Java core (plain Java, no framework)

- OOP & JVM fundamentals: classes, constructors, encapsulation, inheritance,
  polymorphism, abstraction, composition
- Nested & anonymous classes, lambdas, streams, generics, collections
- Exceptions, immutability, equals/hashCode, records
- Concurrency basics: threads, executors, synchronization

## Phase 2 — Spring backend

- Spring Core: IoC, dependency injection, beans, configuration
- Spring MVC / REST APIs, validation, error handling
- Spring Data JPA, transactions, PostgreSQL
- Security: authentication, authorization, JWT

## Phase 3 — Production engineering

- Caching with Redis, messaging with Kafka
- Testing: unit, integration, Testcontainers
- Docker, CI/CD, configuration management
- Observability: logging, metrics, tracing, health checks
- Performance, resilience, and failure-mode handling

## Phase 4 — Distributed systems

- Splitting the monolith, service discovery, API gateway
- Event-driven design, idempotency, distributed transactions
- System design trade-offs, documented as ADRs in `docs/adr/`
