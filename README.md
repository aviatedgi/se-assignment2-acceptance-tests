# Final Projects System - Acceptance Tests

Acceptance tests for the third-year final-projects system (Assignment 2, Part B).
The tests were written before the system exists. They reach the system only through
the `ProjectSystemBridge` interface (Interface Bridge).

## Files

In `src/test/java/projects/acceptance`:

* `AddProjectStoryTest` - story 1, tests T1 and T2
* `RegisterToProjectStoryTest` - story 2, tests T3 and T4
* `ProjectSystemTest` - parent class: chooses the bridge (`setBridge`) and passes every action to it
* `ProjectSystemBridge` - the interface: business actions and the information the tests need
* `StubProjectSystemBridge` - temporary stub with predefined answers for T1-T4
* `RealProjectSystemBridge` - bridge to the real system (not connected yet: every method throws an exception)
* `AcceptanceRunner` - runs all the tests and prints one line per test

In `lib`: `junit-4.13.2.jar` and `hamcrest-core-1.3.jar`.

## Requirements

Java 17 or later.

## Run

Windows:

```
run-acceptance.bat
run-acceptance.bat real
```

Linux / macOS:

```
sh run-acceptance.sh
sh run-acceptance.sh real
```

Without an argument the tests run with the stub. With `real` they run with
`RealProjectSystemBridge`, and all of them fail because the system does not exist yet.

## Run with Maven or an IDE

```
mvn test
mvn test -Dbridge=real
```

In an IDE, open the folder as a Maven project and run the two story test classes.
To choose the bridge, add `-Dbridge=stub` or `-Dbridge=real` to the VM options.

## Note

With the stub, a green run shows that the tests compile and that the bridge is connected.
It does not show that the system is correct.
