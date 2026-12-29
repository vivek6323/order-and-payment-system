# Development workflow

This project follows the workflow used by enterprise backend teams.

## For every topic

1. **Ticket** — a small, clear task with acceptance criteria.
2. **Branch** — `feature/<short-name>`, never work directly on `main`.
3. **Build** — write production code in `src/main/java`, tests in
   `src/test/java`. Small commits with clear messages.
4. **Verify locally** — `mvn verify` must pass before pushing.
5. **Pull request** — describe what changed, why, and how it was tested.
   Link the topic in the README topic map.
6. **Review** — address every review comment; push fixes to the same branch.
7. **CI** — GitHub Actions builds and tests every PR. Red CI blocks merge.
8. **Merge** — squash merge to `main`, delete the branch.

## Commit messages

Use conventional commits:

```text
feat(payment): add wallet payment
fix(account): reject negative deposits
test(order): cover duplicate payment guard
docs: update topic map
chore: add CI pipeline
```

## Definition of done

- Code compiles, tests pass locally and in CI.
- New behaviour has tests, including failure cases.
- README topic map updated with the PR link.
- No secrets, no commented-out code, no debug prints left behind.
