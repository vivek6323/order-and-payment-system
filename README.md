# Order and Payment System

[![CI](https://github.com/vivek6323/order-and-payment-system/actions/workflows/ci.yml/badge.svg)](https://github.com/vivek6323/order-and-payment-system/actions/workflows/ci.yml)

An enterprise-style Java backend project built topic by topic — the way a
production team builds it: one ticket, one branch, tests, a pull request,
review, and CI for every increment.

The system grows in stages: plain Java domain modelling first, then Spring
Boot APIs, persistence, messaging, and production engineering. Every topic
lands as real code in this repository, so the commit and pull-request history
is the showcase.

## Tech stack

- Java 21
- Maven
- JUnit 5
- GitHub Actions (CI)

More arrives as the project grows: Spring Boot, PostgreSQL, Redis, Kafka,
Docker, and observability tooling.

## Run it

```bash
mvn verify
java -cp target/classes com.vivek.orderpayment.OrderPaymentApplication
```

## How this project is built

1. Pick a ticket from the roadmap.
2. Create a feature branch: `feature/<short-name>`.
3. Write the code and its tests.
4. Open a pull request; CI must be green.
5. Review, fix, merge. Update the topic map below.

See [docs/workflow.md](docs/workflow.md) for the full workflow.

## Topic map

Every topic links to the pull request that built it.

| # | Topic | What was built | PR |
|---|-------|----------------|----|
| 0 | Project skeleton | Maven build, CI pipeline, package structure | _this PR_ |
| 1 | Week 1 — OOP & JVM fundamentals | _planned_ | |
| 2 | Nested & anonymous classes | _planned_ | |

The full 88-topic roadmap lives in [docs/roadmap.md](docs/roadmap.md).
