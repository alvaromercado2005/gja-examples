# Person 3: services, JMS and persistence

The portal contains L02-E10–E15, L02-EXT, L03-E01–E06, L06-E01–E07,
L06-E10–E15 and L06-EXT. L06-E08 and L06-E09 run in the `jpa-se` module;
their portal pages show the source and the launch command.

## Run

```sh
mvn test
mvn package
docker compose up -d
mvn -pl jpa-se compile exec:java -Dexec.args=L06-E08
mvn -pl jpa-se compile exec:java -Dexec.args=L06-E09
```

Open `http://localhost:8080/gja` for the portal. REST resources are under
`/gja/api`; the SOAP WSDLs are `/gja/DocumentCalculatorService?wsdl` and
`/gja/RpcCalculatorService?wsdl`. The WSDL snapshots in `portal/src/main/wsdl`
are compiled by Metro's `wsimport` Maven plugin during `generate-sources`;
the SOAP page calls the generated service and port classes.

## Exercises

The five exercises are L02-X10, L03-X01 and L06-X01–X03. Fill the marked
`// TODO (ID, step n)` gaps, remove `@Disabled` from
`portal/src/test/java/cz/vutbr/fit/gja/person3/Person3ExerciseTest.java`, and run
`mvn -pl portal test`. `Person3SolutionTest` checks the sample answers with the
same assertions.

## Implementation notes

- The REST notes resource uses in-memory storage so it can be studied without JPA.
- JMS asynchronous delivery uses a message-driven bean. `setMessageListener` on a
  web-container consumer is not portable. CLIENT_ACKNOWLEDGE is likewise only
  discussed on the page because the web container does not allow that session mode.
- L06-E01's record `@IdClass` is a Hibernate-specific illustration. The
  `@EmbeddedId` example uses the standard mapping.
- L06-E09 includes `.hbm.xml` because the exercise asks for it; Hibernate 7 marks
  this mapping format as legacy. The normal portal mappings use annotations and
  standard `orm.xml`.
- The portal's `show_sql` setting is enabled so the SQL for JPA examples appears
  in the WildFly log.
