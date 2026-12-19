# ledger-core

A single Maven module (Java 17, JUnit 5) that is **already correctly configured**:

- `src/main/java/` — real business code, no generated sources
- `src/test/java/` — tests, excluded from coverage via `sonar.test.inclusions`
- JaCoCo XML is read from `target/site/jacoco/jacoco.xml`

The coverage Sonar reports matches the test-agent summary. No fix needed.
