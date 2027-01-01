package io.github.markus1320.workflow.blocks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WithRetryTest {
    private final int attemptsToSucceed = 3;

    @Test
    public void succeedsOnThirdAttempt() throws Exception {
        Block<Integer, String> flakyWithRetry = new FlakyBlock().withRetry(3);
        String result = flakyWithRetry.run(this.attemptsToSucceed);

        assertEquals("Flaky Block succeded", result);
    }

    @Test
    public void failsWithTwoAttempts() {
        Block<Integer, String> flakyWithRetry = new FlakyBlock().withRetry(2);

        assertThrows(BlockException.class, () -> flakyWithRetry.run(this.attemptsToSucceed));
    }

    @Test
    public void chainPreservesErrorOrigin() throws Exception {
        Block<String, String> trim = new TrimBlock();
        Block<String, Integer> parseNumber = new ParseNumberBlock();
        Block<String, Integer> workflow = trim.then(parseNumber).withRetry(2);

        Result<Integer> result = Result.runSafe(workflow, "abc");

        Result.Failure<?> failure = assertInstanceOf(Result.Failure.class, result);
        assertEquals("parse number", failure.blockName());
    }
}
