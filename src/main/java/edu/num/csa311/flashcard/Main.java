package edu.num.csa311.flashcard;

import edu.num.csa311.flashcard.cli.FlashcardCli;

import picocli.CommandLine;

/** Thin entry point so the artifact's mainClass path stays stable. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new FlashcardCli()).execute(args);
        System.exit(exitCode);
    }
}
