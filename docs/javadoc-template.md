# Javadoc template for every example class

Copy it on top of the main class of each example and fill in every field.

```java
/**
 * <b>LNN-ENN - Title of the example</b>
 *
 * <p><b>Demonstrates:</b> one or two sentences: the idea the student must take away.</p>
 *
 * <p><b>Slides:</b> GJA N (lecture title), slides x-y.</p>
 *
 * <p><b>Try it:</b> where it is in the menu, what to click, and what to look at
 * (the result, the log, the generated SQL...).</p>
 *
 * <p><b>Pitfall:</b> the typical mistake or exam trap this example shows.</p>
 *
 * @see the main API classes or methods used
 */
```

## Comment rules

- Explain **why**, not what.
  - Bad: `// call persist`
  - Good: `// persist() returns nothing: the INSERT is delayed until flush/commit, so the id may still be null here.`
- `// PITFALL:` marks an exam trap or a common mistake.
- `// LEGACY:` shows an old API (commented out) and what replaces it.

## Exercise header

```java
/**
 * <b>LNN-XNN - Exercise: title</b>
 * <p><b>Task:</b> what to complete.</p>
 * <p><b>Check your solution:</b> remove @Disabled from XxxExerciseTest and run mvn -pl portal test.</p>
 * <p><b>Sample solution:</b> exercises.solution.XxxSolution</p>
 */
```
