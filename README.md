# GJAe Examples

Richly annotated examples and fill-in exercises for the lectures of the **GJAe** course
(FIT BUT). One web application with a menu: pick a lecture, open an example, run its live
demo and read its source code on the same page.

| Lecture | Topic | Where |
|---|---|---|
| 0 | How to use the portal | `portal` |
| 1 | Servlets, JSP | `portal` |
| 2 | Testing, Maven, CDI, JAX-RS, JAXB, JAX-WS | `portal` |
| 3 | JMS | `portal` |
| 4 | EJB, Jakarta Faces | `portal` |
| 5 | PrimeFaces | `portal` |
| 6 | JPA, Hibernate | `portal` + `jpa-se` (console examples) |
| 7 | Spring | `spring-examples` (separate Spring Boot app) |

## Requirements

- JDK 21
- Maven 3.9+
- Docker Desktop (or Docker Engine with the Compose plugin)

## Build and run

```bash
mvn package            # builds everything and runs the tests
docker compose up      # starts WildFly (portal) and the Spring app
```

- Portal: <http://localhost:8080/gja>
- Spring examples: <http://localhost:8081>
- WildFly admin console: <http://localhost:9990> (admin / Admin123!)

After changing the portal, run `mvn -pl portal package` again: WildFly redeploys the new WAR
automatically. Stop everything with `Ctrl+C` or `docker compose down`.

Java SE examples of lecture 6 (no server):

```bash
mvn -pl jpa-se compile exec:java                         # list them
mvn -pl jpa-se compile exec:java -Dexec.args="SMOKE"     # run one
```

### Without Docker

Install WildFly (JDK 21 build), start it with `bin/standalone.sh -c standalone-full.xml`
(Windows: `standalone.bat`) and copy `portal/target/gja.war` into
`standalone/deployments/`. The **full** profile is required for JMS.

## Project structure

```
gja-examples/
├── pom.xml                      parent POM: Java 21, all versions
├── docker-compose.yml           WildFly (full profile) + Spring Boot app
├── AI_CONTEXT.md                context to paste when asking an AI assistant for help
├── portal/                      Jakarta EE 10 WAR (lectures 0-6)
│   └── src/main/
│       ├── java/cz/vutbr/fit/gja/
│       │   ├── portal/          menu, catalog, source viewer (leader only)
│       │   └── lNN/<example>/   one package per lecture and example
│       │       └── exercises/   fill-in exercises (+ exercises/solution/)
│       ├── resources/catalog/   lectures.json + lNN.json (one file per lecture)
│       └── webapp/
│           ├── WEB-INF/templates/   main.xhtml (layout), example.xhtml (example page)
│           └── lNN/                 pages of each lecture
├── jpa-se/                      lecture 6 console examples (Hibernate + H2)
├── spring-examples/             lecture 7 (Spring Boot, port 8081)
└── docs/                        product documentation, templates
```

## How to add an example

1. **Code** in `portal/src/main/java/cz/vutbr/fit/gja/lNN/<example>/` with the class Javadoc
   from `docs/javadoc-template.md`.
2. **Page** `portal/src/main/webapp/lNN/<example>.xhtml`: copy `l00/hello.xhtml`, change
   `exampleId` and write the `demo` section. Use the class `gja-log` to show a live log.
3. **Register** it in `portal/src/main/resources/catalog/lNN.json`:

```json
{
  "id": "L06-E03",
  "title": "Persistence context: one instance per identity",
  "slides": "10-13",
  "level": "basic",
  "page": "/l06/persistence-context.xhtml",
  "sources": [
    "java/cz/vutbr/fit/gja/l06/pc/PersistenceContextDemo.java",
    "webapp/l06/persistence-context.xhtml"
  ],
  "summary": "Two find() calls with the same id return the same Java object.",
  "keyPoints": [
    "Only one SELECT is executed for the two find() calls.",
    "PITFALL: after em.clear() the old reference is detached."
  ]
}
```

- `level`: `basic`, `intermediate`, `extended` or `exercise`.
- `sources`: paths starting with `java/` (from `src/main/java`) or `webapp/` (from `src/main/webapp`).
  They are shown as tabs under the demo.
- Key points starting with `PITFALL` are highlighted in red.
- Spring examples (lecture 7) use an absolute URL in `page`, e.g. `http://localhost:8081/di`.

## How to add an exercise

Copy the pattern of **L00-X01**:

- an interface (the contract), `exercises/XxxExercise.java` with
  `// TODO (LNN-XNN, step n): hint` markers and `exercises/solution/XxxSolution.java`;
- in `src/test/java`: an abstract test, a `...SolutionTest` (always runs) and an
  `...ExerciseTest` marked `@Disabled` that students enable.

## Conventions

- Code, comments and UI in **English**. Only `jakarta.*` packages.
- One example = one idea. Comments explain **why**, not what.
- Exam traps: `// PITFALL:`. Deprecated APIs only inside `// LEGACY:` comments.
- Shared JMS destinations: `java:app/jms/GjaQueue`, `java:app/jms/GjaTopic` (defined in `web.xml`).
- Shared persistence unit: `gja` (`@PersistenceContext(unitName = "gja")`), H2 in memory.

## Program documentation

```bash
mvn javadoc:aggregate      # -> target/reports/apidocs/index.html
```

## Troubleshooting

- **Port 8080 already in use**: another server is running; stop it or change the port in `docker-compose.yml`.
- **The portal does not update**: check that `portal/target/gja.war` was rebuilt; look at `docker compose logs wildfly`.
- **Linux: WildFly cannot write `gja.war.deployed`**: run `chmod -R a+w portal/target` once (the container user is not you).
- **Example missing from the menu**: the JSON in `catalog/lNN.json` is broken; the server log says
  "Could not load the catalog".
- Spring examples stop responding after mvn package while running: run docker compose restart spring.
