# Roadmap — all 88 topics

One growing enterprise system, built in learning order. Every topic below is
covered in depth the same way: a realistic scenario in this codebase, code
written by hand on a feature branch, tests (including failure cases), a pull
request with senior-style review, green CI, and an interview question answered
from the work itself. The README topic map links each finished topic to its PR.

## Phase 1 — Java core & low-level design (topics 1–19)

Plain Java domain modelling in the order-and-payment codebase: OOP, collections, concurrency, SOLID, design patterns, and LLD. No framework yet — the domain rules live in our own code, with unit tests.

| Step | Topic | Status |
|---:|---|---|
| 1 | OOP and the JVM | 🔨 In progress — Issue #3, branch `feature/topic-01-bank-account` |
| 2 | Nested, Inner, Local and Anonymous Classes in Depth: Ownership and Capture in the Order-and-Payment System | Planned |
| 3 | Exception Handling in Depth: When a Payment Timeout Is Not a Failure | Planned |
| 4 | Garbage Collection and JVM Memory in Depth: Heap Generations, G1 and ZGC, and Debugging OutOfMemoryError in the Order-and-Payment System | Planned |
| 5 | Collections Internals I — Lists, Maps & the HashMap Deep Dive | Planned |
| 6 | Strings in Depth: Immutability, the String Pool, and Costly Concatenation in the Order-and-Payment System | Planned |
| 7 | Generics in Depth — Type Erasure, Wildcards and PECS in the Order-and-Payment System | Planned |
| 8 | Lambdas, Streams & Optional in Depth | Planned |
| 9 | Collections II, Multithreading & Concurrency | Planned |
| 10 | Async in Java and Spring in Depth: CompletableFuture, @Async, Virtual Threads, and Async Kafka Notifications | Planned |
| 11 | Modern Java (17 / 21 / 25) & Serialization | Planned |
| 12 | Java 8 vs 11 vs 17 vs 21 vs 25 LTS: Migrating the Order-and-Payment System Without Breaking Payments | Planned |
| 13 | Enums, Annotations and Reflection in Depth: Making Illegal Payment States Unrepresentable | Planned |
| 14 | Date, Time and IO/NIO in Depth: Fixing Payment Timestamps and Streaming CSV Exports in the Order-and-Payment System | Planned |
| 15 | Jackson & Gson in Depth: JSON Contracts for Orders and Payments | Planned |
| 16 | SOLID — With Before/After Code | Planned |
| 17 | Design Patterns — Classic & Modern Java | Planned |
| 18 | Classic LLD I — Parking Lot & Movie Ticket Booking | Planned |
| 19 | Classic LLD II — Rate Limiter, LRU Cache & the Project Domain Model | Planned |

## Phase 2 — Spring backend (topics 20–27)

The same domain becomes a Spring Boot service: REST APIs, dependency injection, MVC/WebFlux, API contracts, and running on a real server.

| Step | Topic | Status |
|---:|---|---|
| 20 | Spring Boot Core & REST | Planned |
| 21 | Spring Core in Depth — IoC Container, Bean Lifecycle, Profiles, Events, and AOP | Planned |
| 22 | Spring MVC in Depth: DispatcherServlet, Handler Resolution, and Async Request Handling | Planned |
| 23 | Spring WebFlux in Depth: Mono and Flux, Reactive REST, WebClient, Backpressure, and Reactive Repositories in the Order-and-Payment System | Planned |
| 24 | How Spring Boot Runs on a Server in Depth: Embedded Tomcat, Fat Jar, systemd, Profiles, Ports, Logs, and Health Checks | Planned |
| 25 | OpenAPI and Swagger in Depth — Contract-First API Design in the Order-and-Payment System | Planned |
| 26 | Spring AI in Depth: ChatClient, Prompts, Embeddings and RAG, Tool Calling and Guardrails in the Order-and-Payment System | Planned |
| 27 | Quarkus for Interviews — CDI, RESTEasy Reactive, Panache, Config and Native Image in the Order-and-Payment System | Planned |

## Phase 3 — Data layer (topics 28–38)

Persistence done properly: JPA/Hibernate, transactions, SQL depth, database choice and design, migrations.

| Step | Topic | Status |
|---:|---|---|
| 28 | Data — JPA/Hibernate, Transactions & SQL for Interviews | Planned |
| 29 | SQL for Interviews — Joins to Window Functions | Planned |
| 30 | JDBC & Connection Pooling in Depth — Connection, PreparedStatement, ResultSet, HikariCP, Batching, and Transactions in the Order-and-Payment System | Planned |
| 31 | JPA & Hibernate in Depth | Planned |
| 32 | Spring Data JPA in Depth: Repositories, Derived Queries, @Query, Pagination, Specifications, and Auditing | Planned |
| 33 | ACID Properties in Depth — Atomicity, Consistency, Isolation, Durability in the Order-and-Payment System | Planned |
| 34 | Normalization and Denormalization in Depth — 1NF to 3NF in the Order-and-Payment System | Planned |
| 35 | Choosing a Database: SQL vs NoSQL in Depth — Decision Framework by Data Shape, Access Pattern, Consistency, Scale and Cost | Planned |
| 36 | SQL Databases Compared in Depth: PostgreSQL vs MySQL vs Oracle vs SQL Server — When to Pick Which in the Order-and-Payment System | Planned |
| 37 | Enterprise Database Design in Depth: Orders, Payments and Customers End to End | Planned |
| 38 | Database Migrations in Depth: Flyway and Liquibase, Rollback, Expand-Contract, and Backfilling Payments | Planned |

## Phase 4 — Security, batch, testing & performance (topics 39–46)

Spring Security and OWASP, batch processing and scheduling, serious testing, and measuring performance instead of guessing.

| Step | Topic | Status |
|---:|---|---|
| 39 | Spring Security — JWT, Roles & API Attacks | Planned |
| 40 | Vulnerability & OWASP in Depth: SQL Injection, XSS, SSRF, Broken Access Control, Insecure Deserialization and Secrets in the Order-and-Payment System | Planned |
| 41 | Spring Batch — Chunk Processing at Scale | Planned |
| 42 | File Processing in Depth: Streaming, Validation, and Restartable Spring Batch Settlement in the Order-and-Payment System | Planned |
| 43 | Cron Jobs & Scheduling in Depth: @Scheduled, Quartz, ShedLock, and Idempotent Jobs in the Order-and-Payment System | Planned |
| 44 | Testing & Quality — JUnit, Mockito, Testcontainers | Planned |
| 45 | Performance Fundamentals in Depth: Latency, Throughput, Scalability, Reliability, SLOs, Percentiles and Trade-offs in the Order-and-Payment System | Planned |
| 46 | Performance Testing in Depth — Load, Stress and Soak Testing in the Order-and-Payment System | Planned |

## Phase 5 — Microservices & event-driven systems (topics 47–67)

Split the monolith: discovery, gateway, resilience, Kafka end to end, sagas, CQRS, webhooks, and failure handling.

| Step | Topic | Status |
|---:|---|---|
| 47 | Splitting the Monolith & Spring Cloud | Planned |
| 48 | Spring Cloud in Depth: Eureka, Gateway, Config, Resilience4j, and Microservices Failure Modes | Planned |
| 49 | Service Discovery in Depth: Eureka, Consul, etcd, and Failure Modes in the Order-and-Payment System | Planned |
| 50 | Forward and Reverse Proxy in Depth — Nginx, Load Balancing, TLS Termination and Caching in the Order-and-Payment System | Planned |
| 51 | API Gateway in Depth: Spring Cloud Gateway, Routing, Authentication, Rate Limiting, Request Aggregation, BFF, and Gateway vs Service Mesh | Planned |
| 52 | Distributed Rate Limiting in Depth: Token Bucket, Sliding Window, and Redis Across Instances | Planned |
| 53 | Feign Client in Depth: Declarative REST Clients for Orders, Payments, and Notifications | Planned |
| 54 | Service Mesh in Depth — Sidecars, Istio and Linkerd, mTLS, Traffic Splitting, Observability and Resilience | Planned |
| 55 | Quarkus Microservices for Interviews — Mutiny, Kafka, Health, Fault Tolerance, and Deployment in the Order-and-Payment System | Planned |
| 56 | Kafka & Event-Driven Design | Planned |
| 57 | Kafka Internals in Depth: Brokers, Partitions, Replication, ISR, Leader Election, KRaft, Log Segments, Retention and Failure Modes | Planned |
| 58 | Kafka Producer & Consumer in Depth: Acks, Idempotence, Transactions, and Exactly-Once in the Order-and-Payment System | Planned |
| 59 | Event-Driven Architecture in Depth — Events, Outbox, and Idempotent Consumers in the Order-and-Payment System | Planned |
| 60 | Two-Phase Commit and Distributed Transactions: Why 2PC Blocks — and the Saga + Outbox Alternative in Order-and-Payment | Planned |
| 61 | Saga Design Pattern in Depth — Building a Payment Saga in the Order-and-Payment System | Planned |
| 62 | CQRS in Depth — Separate Read and Write Models in the Order-and-Payment System | Planned |
| 63 | Webhooks in Depth — Signatures, Retries, Idempotency and Ordering in the Order-and-Payment System | Planned |
| 64 | Polling & Event Delivery in Depth: Short vs Long Polling, Webhooks vs Kafka, and the Outbox in the Order-and-Payment System | Planned |
| 65 | Kafka Retry & Failure Handling in Depth: Consumer Retry, Backoff, RetryableTopic, DLT, Seek, and Poison Messages | Planned |
| 66 | Dead Letter Queue in Depth — DLQ Design, Poison Messages, Retry Exhaustion, and Safe Replay in Kafka | Planned |
| 67 | Kafka Streams & Schema in Depth: Avro, Schema Registry, Kafka Streams, ksqlDB, Stream Joins and Windowing in the Order-and-Payment System | Planned |

## Phase 6 — Caching, delivery & Kubernetes (topics 68–74)

Redis and resilience, Docker, build tools, CI/CD pipelines, infrastructure as code, and Kubernetes.

| Step | Topic | Status |
|---:|---|---|
| 68 | Redis, Caching & Resilience | Planned |
| 69 | Resilience in Depth: Timeouts, Retries, Circuit Breakers, and Graceful Degradation in Checkout | Planned |
| 70 | Docker & Delivery — Compose and CI | Planned |
| 71 | Build Tools: Maven & Gradle in Depth — Maven Lifecycle, Gradle Tasks, Dependencies, Plugins, Multi-Module Builds and CI | Planned |
| 72 | CI/CD Pipelines in Depth: GitHub Actions, Jenkins, Blue-Green, Rolling and Canary Deployments, and Rollback in the Order-and-Payment System | Planned |
| 73 | Infrastructure as Code in Depth: Terraform, CloudFormation, Modules, State, Environments, Drift and Safe Changes for the Order-and-Payment System | Planned |
| 74 | Kubernetes in Depth: Pods, Deployments, Services, Ingress, ConfigMaps and Secrets, HPA, and Probes in the Order-and-Payment System | Planned |

## Phase 7 — System design, observability & AWS (topics 75–82)

HLD building blocks and classic designs applied to this system, production observability, and deploying/operating on AWS.

| Step | Topic | Status |
|---:|---|---|
| 75 | HLD Building Blocks — Scaling, CAP & Consistency | Planned |
| 76 | Classic Designs I — URL Shortener & Notification System | Planned |
| 77 | Classic Designs II — Chat/Feed, Ride-Hailing & Observability | Planned |
| 78 | Actuator & Observability in Depth: Health, Metrics, and Production Debugging in the Order-and-Payment System | Planned |
| 79 | AWS Core — IAM, VPC, EC2, S3, RDS & Deployment | Planned |
| 80 | AWS Messaging & NoSQL in Depth: SQS, SNS, DynamoDB, Queues vs Topics, DLQ, Ordering, Partition Keys, Idempotency and Cost | Planned |
| 81 | AWS Containers & Deployment in Depth: ECS and EKS, Docker, Load Balancers, Auto Scaling, Rolling Deployments, Health Checks and Cost | Planned |
| 82 | AWS Operations — CloudWatch, Lambda, Alarms & Cost | Planned |

## Phase 8 — DSA, mocks & interview readiness (topics 83–88)

DSA depth inside the project domain, timed mock LLD/HLD, production scenarios, and the final interview kit.

| Step | Topic | Status |
|---:|---|---|
| 83 | DSA Sprint & Java Rapid-Fire | Planned |
| 84 | Sorting Algorithms in Depth: Merge Sort, Quick Sort, Heap Sort, and Stability in the Order-and-Payment System | Planned |
| 85 | DSA Backtracking in Depth: Subsets, Permutations, Combination Sum, N-Queens and Sudoku in the Order-and-Payment System | Planned |
| 86 | Mock LLD & HLD — Timed, Out Loud, Recorded | Planned |
| 87 | Production Scenarios & the 5-Minute Project Story | Planned |
| 88 | Final Week — Revision, Full Mock & the Interview Kit | Planned |

## Depth standard for every topic

- **Scenario first:** the topic starts from a real ticket/incident in this system.
- **Build:** production code plus tests on a feature branch; no toy snippets.
- **Failure mode:** break it the way production breaks, then fix and prove it.
- **Review:** PR reviewed like a senior would — trade-offs, edge cases, naming.
- **Showcase:** README topic map updated with the PR link; weekly release tag.
