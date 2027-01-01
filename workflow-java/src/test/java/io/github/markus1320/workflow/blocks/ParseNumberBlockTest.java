package io.github.markus1320.workflow.blocks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ParseNumberBlockTest {

    @Test
    void parsesNumber() throws Exception {
        assertEquals(42, new ParseNumberBlock().run("42"));
    }

    @Test
    void rejectsText() {
        assertThrows(NumberFormatException.class, () -> new ParseNumberBlock().run("abc"));
    }
}
