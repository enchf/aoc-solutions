# Advent of Code Solutions

This Maven project supports solutions in Java, Scala 3, Kotlin, and Groovy. Open `pom.xml` in your IDE and use JDK 17 or later and Maven 3.9 or later. Run the commands below from the project root. The settings in `.mvn/` tell Maven to download the compilers and dependencies from Maven Central and use your usual local cache.

Run `./aoc list` to find solutions in this project. You can try all four languages in the [library’s runnable examples for the fictional 2099 edition](https://github.com/enchf/advent-of-code/tree/main/examples).

## Add a solution

To generate a Kotlin solver for day 1 of the 2026 edition, run the following command.

```sh
./aoc new 2026 1 kotlin --class FirstPuzzle
```

The language can be `java`, `scala`, `kotlin`, or `groovy`. If you omit `--class`, day 1 gets the class name `Day01`. The command above creates the following files.

- `src/main/kotlin/io/github/enchf/aoc/solutions/FirstPuzzle.kt`
- `src/main/resources/aoc/2026/day-01/description.md`
- `src/main/resources/aoc/2026/day-01/input.txt`
- `src/main/resources/aoc/2026/day-01/samples/01.txt`

Implement `solvePartOne` in the generated class. To fill the first sample from standard input and the official input from a file, use the following commands.

```sh
./aoc input add 2026 1 --sample 1 --from - < sample.txt
./aoc input add 2026 1 --from input.txt
```

Use `./aoc input add 2026 1 --sample` to create the first available sample from 1 through 99. If the destination file already contains data, the command reports an error and preserves its contents. For part two, implement `PartTwoSolver` and its `solvePartTwo` method in the same class.

Write your puzzle notes in `description.md` to display them on their own or before a run. All implementations for the same day share this file.

```sh
./aoc show 2026 1
./aoc run 2026 1 --sample 1 --show-description
./aoc run 2026 1
./aoc run 2026 1 --part 2
```

The launcher compiles the sources before running the CLI. This project sets `aoc.package=io.github.enchf.aoc.solutions` in [aoc.properties](aoc.properties). To override it, set `AOC_PACKAGE` for the shell session or pass `--package` for a single command. The command-line option takes precedence. After moving or deleting a class, run `mvn clean` to remove its compiled files from the classpath.

## CLI dependency

Maven downloads `io.github.enchf:advent-of-code-cli:0.8.0` from Maven Central. The artifact includes the `new`, `input add`, `list`, `show`, and `run` commands and templates for all four languages. Run `./aoc new --help` for the generator’s options.
