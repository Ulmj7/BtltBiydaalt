package edu.num.csa311.flashcard.io;

import edu.num.csa311.flashcard.model.Card;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads cards from a plain-text file.
 *
 * <p>File format:</p>
 * <pre>
 * # Comments start with '#' and are ignored.
 * # Blank lines are ignored.
 * question | answer
 * Mongolia's capital | Ulaanbaatar
 * </pre>
 *
 * <p>The first pipe character splits question from answer. Surrounding
 * whitespace is trimmed from both sides. Malformed lines are rejected with
 * a line-numbered exception so the user can fix the source file.</p>
 */
public final class CardLoader {

    private static final String SEPARATOR = "|";

    private CardLoader() {
    }

    public static List<Card> load(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String raw = lines.get(i);
            int lineNumber = i + 1;
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            int sep = line.indexOf(SEPARATOR);
            if (sep < 0) {
                throw new IllegalArgumentException(
                    "Invalid card on line " + lineNumber + " of " + path
                        + ": expected 'question | answer', got: " + raw);
            }
            String question = line.substring(0, sep).trim();
            String answer = line.substring(sep + 1).trim();
            if (question.isEmpty() || answer.isEmpty()) {
                throw new IllegalArgumentException(
                    "Empty question or answer on line " + lineNumber + " of " + path);
            }
            cards.add(new Card(question, answer));
        }
        if (cards.isEmpty()) {
            throw new IllegalArgumentException(
                "No cards found in " + path + ". Add at least one 'question | answer' line.");
        }
        return cards;
    }
}
