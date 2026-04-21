package edu.num.csa311.flashcard.io;

import edu.num.csa311.flashcard.model.Card;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CardLoaderTest {

    @Test
    void loadsQuestionAndAnswerSkippingCommentsAndBlanks(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("cards.txt");
        Files.writeString(file, String.join("\n",
            "# a comment",
            "",
            "Capital of Mongolia | Ulaanbaatar",
            "  2 + 2   |   4  ",
            "# trailing comment"
        ), StandardCharsets.UTF_8);

        List<Card> cards = CardLoader.load(file);

        assertEquals(2, cards.size());
        assertEquals("Capital of Mongolia", cards.get(0).getQuestion());
        assertEquals("Ulaanbaatar", cards.get(0).getAnswer());
        assertEquals("2 + 2", cards.get(1).getQuestion());
        assertEquals("4", cards.get(1).getAnswer());
    }

    @Test
    void rejectsLineWithoutSeparator(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.txt");
        Files.writeString(file, "no separator here\n", StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> CardLoader.load(file));
    }

    @Test
    void rejectsEmptyFile(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("empty.txt");
        Files.writeString(file, "# only comments\n\n", StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> CardLoader.load(file));
    }
}
