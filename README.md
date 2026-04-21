# Flashcard CLI — CSA311 Биедаалт №1

Command-line flashcard trainer written in Java. Built as the first assignment
for the "Программ хангамжийн бүтээлт" course.

## Build and run

```bash
mvn package
java -jar target/flashcard.jar samples/mongolia.txt --order random --repetitions 2
```

`mvn package` produces an executable (shaded) JAR at `target/flashcard.jar`.

## Usage

```
flashcard <cards-file> [options]
```

Options:

| Flag | Description |
| --- | --- |
| `--help` | Print the help text and exit. |
| `--order <order>` | Ordering strategy. One of `random`, `worst-first`, `recent-mistakes-first`. Default: `random`. |
| `--repetitions <num>` | How many times each card must be answered correctly before it is considered learned. Default: `1`. |
| `--invertCards` | Swap each card's question and answer. Default: `false`. |

While a session is running, type `:q` to quit early.

## Cards file format

A plain-text file with one card per line:

```
# Comments start with '#'.
# Blank lines are ignored.
question | answer
Capital of Mongolia | Ulaanbaatar
```

The first `|` character is the separator; whitespace around both sides is
trimmed. See `samples/mongolia.txt` for a working example.

## Project layout

```
src/main/java/edu/num/csa311/flashcard/
  Main.java                 entry point
  cli/FlashcardCli.java     picocli command definition
  app/FlashcardGame.java    interactive study loop
  io/CardLoader.java        text-file parser
  model/Card.java           card + in-memory state
  model/RoundStats.java     per-round metrics
  organizer/                CardOrganizer interface + implementations
  achievement/              Achievement interface + implementations + manager
```

## Card organizers

`CardOrganizer` is the ordering strategy interface. Three implementations ship:

- **RandomSorter** — shuffles each round.
- **WorstFirstSorter** — cards with the most wrong answers first.
- **RecentMistakesFirstSorter** — cards that were wrong in the previous
  round come first; the relative order within each group is preserved.

## Achievements

Evaluated at the end of every round; each fires at most once per session.

- **SPEED** — average response time for a round under 5 seconds.
- **CORRECT** — every card in the last round answered correctly.
- **REPEAT** — some card has been asked more than 5 times.
- **CONFIDENT** — some card has been answered correctly at least 3 times.

## Quality + site

```bash
mvn verify      # compile + unit tests
mvn site        # generates target/site with Javadoc, JXR, tests, checkstyle
```

`mvn site` is what the assignment requires; the GitHub Actions workflow in
`.github/workflows/build.yml` runs both `verify` and `site` on every push.
