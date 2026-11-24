# Context for AI assistants

Paste this whole file at the start of every conversation with an AI assistant about this
project, and attach the PDF of the lecture you are working on.

---

You are helping me write teaching examples for the university course GJAe
(Java web/enterprise development, FIT BUT). Future students will learn from them.

PROJECT
- Maven multi-module project "gja-examples": modules portal (WAR), jpa-se (console), spring-examples (Spring Boot).
- portal runs on WildFly with the FULL profile (standalone-full.xml).
- Java 21, Jakarta EE 10. ALWAYS jakarta.* packages, NEVER javax.*.
- Database: H2 in memory. In the portal use the persistence unit "gja":
  @PersistenceContext(unitName = "gja") EntityManager em;  (Hibernate is WildFly's JPA provider)
- JMS destinations already defined: java:app/jms/GjaQueue and java:app/jms/GjaTopic.
- UI: Facelets (Jakarta Faces 4) + PrimeFaces 14. Namespaces: xmlns:h="jakarta.faces.html",
  xmlns:f="jakarta.faces.core", xmlns:ui="jakarta.faces.facelets", xmlns:p="http://primefaces.org/ui".
- Package of an example: cz.vutbr.fit.gja.lNN.<example>. Page: portal/src/main/webapp/lNN/<example>.xhtml.
- Bean names must be unique in the whole portal: always prefix them with the lecture,
  e.g. @Named("l03QueueBean"). Never use a bare @Named on a class with a common name.

HOW AN EXAMPLE PAGE IS WRITTEN (copy of the model page)
<ui:composition xmlns="http://www.w3.org/1999/xhtml" xmlns:h="jakarta.faces.html"
                xmlns:f="jakarta.faces.core" xmlns:ui="jakarta.faces.facelets" xmlns:p="http://primefaces.org/ui"
                template="/WEB-INF/templates/example.xhtml">
    <ui:param name="exampleId" value="LNN-ENN"/>
    <ui:define name="demo"> ...small live demo, inside an h:form... </ui:define>
    <ui:define name="explanation"> optional <section class="gja-section"><h2>..</h2>..</section> </ui:define>
</ui:composition>
The template adds title, slides, summary, key points and the source code automatically.
For a live log use: <h:panelGroup id="log" layout="block" styleClass="gja-log">...</h:panelGroup>

CATALOG ENTRY (portal/src/main/resources/catalog/lNN.json)
{ "id": "LNN-ENN", "title": "...", "slides": "x-y", "level": "basic|intermediate|extended|exercise",
  "page": "/lNN/<example>.xhtml",
  "sources": ["java/cz/vutbr/fit/gja/lNN/<example>/Xxx.java", "webapp/lNN/<example>.xhtml"],
  "summary": "...", "keyPoints": ["...", "PITFALL: ..."] }

EXERCISES
- Interface + XxxExercise (with "// TODO (LNN-XNN, step n): hint" and no answer)
  + exercises.solution.XxxSolution.
- Tests: abstract JUnit 5 test with a factory method, XxxSolutionTest (enabled),
  XxxExerciseTest (@Disabled until the student solves it).

STYLE
- Code, comments, UI text and names in ENGLISH.
- One example = one idea, short (about 50-120 lines per class).
- Class Javadoc: what it demonstrates, slides covered, how to try it, pitfall it avoids.
- Comments explain WHY, not WHAT. Mark exam traps with // PITFALL:
- Deprecated or removed APIs only inside // LEGACY: comments, with the modern replacement.
- If you are not sure an API exists in these versions, say so instead of guessing.

The lecture slides are attached. Cover what they show, in their order.
