# Work Orders API — Starter (Maven)

**Goal:** Provide a minimal, review-ready Java + JDBC + JUnit project that demonstrates USPS KSAs:
- Programming in **JAVA** and **SQL**
- **Test / debug / repair** with JUnit and logging
- **SDLC** discipline with schema, docs, and tests

## Quick Start
```bash
mvn -q -DskipTests package
mvn -q test
java -cp target/workorders-api-0.1.0-SNAPSHOT.jar com.jmillony.wo.App
```

**DB URL:** Defaults to `jdbc:h2:./workorders;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;AUTO_SERVER=TRUE`  
Override via env var: `DB_URL=jdbc:h2:mem:testdb mvn test`

## Structure
- `src/main/java/com/jmillony/wo/` — code (App, Db, DAO, model)
- `src/main/resources/schema.sql` — table DDL
- `src/test/java/com/jmillony/wo/WorkOrderDaoTest.java` — passing CRUD test

## Endpoints (optional next step)
- Convert to Spring Boot or a simple servlet and expose `/workorders` CRUD.

## Notes
- Keep commits atomic (e.g., `feat(dao): add CRUD for work_orders`).
- Add `TESTPLAN.md` and `CHANGELOG.md` if you extend functionality.
