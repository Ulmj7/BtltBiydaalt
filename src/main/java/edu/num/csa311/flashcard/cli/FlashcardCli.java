package edu.num.csa311.flashcard.cli;

import edu.num.csa311.flashcard.achievement.AchievementManager;
import edu.num.csa311.flashcard.app.FlashcardGame;
import edu.num.csa311.flashcard.app.FlashcardGame.Config;
import edu.num.csa311.flashcard.io.CardLoader;
import edu.num.csa311.flashcard.model.Card;
import edu.num.csa311.flashcard.organizer.CardOrganizer;
import edu.num.csa311.flashcard.organizer.OrganizerFactory;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * Entry point invoked by {@link edu.num.csa311.flashcard.Main}. Wraps the
 * CLI arguments, validates them and hands control to {@link FlashcardGame}.
 */
@Command(
    name = "flashcard",
    mixinStandardHelpOptions = false,
    description = "Practice flashcards from the command line."
)
public final class FlashcardCli implements Callable<Integer> {

    @Parameters(
        index = "0",
        arity = "0..1",
        paramLabel = "<cards-file>",
        description = "Path to the text file containing cards (question | answer per line)."
    )
    private Path cardsFile;

    @Option(
        names = {"-h", "--help"},
        description = "Show this help message and exit.",
        help = true
    )
    private boolean helpRequested;

    @Option(
        names = "--order",
        paramLabel = "<order>",
        description = "Ordering strategy. Options: random, worst-first, recent-mistakes-first. "
            + "Default: ${DEFAULT-VALUE}.",
        defaultValue = OrganizerFactory.RANDOM
    )
    private String order;

    @Option(
        names = "--repetitions",
        paramLabel = "<num>",
        description = "How many times each card must be answered correctly before it is considered learned. "
            + "Default: 1."
    )
    private Integer repetitions;

    @Option(
        names = "--invertCards",
        description = "Swap each card's question and answer. Default: false."
    )
    private boolean invertCards;

    private final PrintStream out;
    private final PrintStream err;
    private final BufferedReader in;

    public FlashcardCli() {
        this(System.out, System.err, new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8)));
    }

    public FlashcardCli(PrintStream out, PrintStream err, BufferedReader in) {
        this.out = out;
        this.err = err;
        this.in = in;
    }

    @Override
    public Integer call() {
        if (helpRequested) {
            CommandLine.usage(this, out);
            return 0;
        }

        if (cardsFile == null) {
            err.println("Error: <cards-file> is required.");
            err.println();
            CommandLine.usage(this, err);
            return 2;
        }

        List<String> supported = OrganizerFactory.supportedNames();
        if (!supported.contains(order)) {
            err.println("Error: invalid --order value '" + order + "'. Supported: " + supported);
            return 2;
        }

        int reps = repetitions == null ? 1 : repetitions;
        if (reps < 1) {
            err.println("Error: --repetitions must be >= 1.");
            return 2;
        }

        List<Card> cards;
        try {
            cards = CardLoader.load(cardsFile);
        } catch (Exception ex) {
            err.println("Error: could not load cards: " + ex.getMessage());
            return 2;
        }

        if (invertCards) {
            for (Card card : cards) {
                card.setInverted(true);
            }
        }

        CardOrganizer organizer = OrganizerFactory.create(order);
        AchievementManager achievements = AchievementManager.withDefaults();
        Config config = new Config(reps, organizer);

        FlashcardGame game = new FlashcardGame(cards, config, achievements, in, out);
        return game.run();
    }
}
