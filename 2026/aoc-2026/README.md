# Advent of Code 2026 (Java)

Maven project, Java 21, JUnit 5.

## Layout

```
src/main/java/aoc/
  Main.java          runner: executes days against inputs/dayNN.txt
  Day.java           interface every day implements (part1 / part2)
  days/DayNN.java    one class per puzzle day
  util/Input.java    input loading and splitting helpers
  tools/NewDay.java  generates a new day (class + test + input file)
src/test/java/aoc/days/DayNNTest.java   one test class per day
inputs/dayNN.txt     your personal puzzle inputs (git-ignored)
```

## Starting a day

```
newday 3            # Windows wrapper; or: mvn compile exec:java -Dexec.mainClass=aoc.tools.NewDay "-Dexec.args=3"
newday 1-12         # scaffold a range
```

This creates `Day03.java`, `Day03Test.java` and an empty `inputs/day03.txt`. Paste your puzzle input into
the input file, and the example from the puzzle text into the test (the generated tests are `@Disabled` until
you fill them in, so the build stays green).

## Running

```
aoc                 # latest day
aoc 3               # one day
aoc all             # every day that exists
```

Without the wrapper: `mvn -q compile exec:java "-Dexec.args=3"` (keep the quotes in PowerShell).

## Testing

```
mvn test
mvn test -Dtest=Day03Test
```

Inputs are git-ignored on purpose: Advent of Code asks people not to publish their puzzle inputs.
