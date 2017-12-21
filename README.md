# Builder in Java

**Pattern type:** Creational (GoF).

Construct an immutable request description from a path and optional headers.

## Design tradeoff

Named construction steps clarify optional settings. Building requires a defensive copy.

## Big O complexity

For h headers, build uses O(h) expected time and O(h) space.

## Run the example and tests

```sh
javac BuilderExample.java PatternTest.java
java BuilderExample
java -ea PatternTest
```

Example output

```text
{Accept=text/plain}
```
