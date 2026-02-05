package tests;

import org.junit.jupiter.api.Test;
import core.GameEngine;
import core.ScoreManager;
import static org.junit.jupiter.api.Assertions.*;

public class PatternAndScoreTests {

    // Pattern-related tests
    @Test
    void testPatternGrowth() {
        GameEngine engine = new GameEngine();
        engine.addNewColor();
        assertEquals(1, engine.getPattern().size(), "Pattern should have 1 element after one addition.");
    }

    @Test
    void testResetClearsPattern() {
        GameEngine engine = new GameEngine();
        engine.addNewColor();
        engine.reset();
        assertTrue(engine.getPattern().isEmpty(), "Pattern should be empty after reset.");
    }

    // Score-related tests
    @Test
    void testTop10Constraint() {
        ScoreManager<Integer> scores = new ScoreManager<>();
        // Add 15 scores to check if it caps at 10
        for(int i = 1; i <= 15; i++) {
            scores.addScore(i);
        }

        assertEquals(10, scores.getTopScores().size(), "Score list must not exceed 10 entries.");
        assertEquals(15, scores.getTopScores().get(0), "The highest score (15) should be at the top.");
    }
}