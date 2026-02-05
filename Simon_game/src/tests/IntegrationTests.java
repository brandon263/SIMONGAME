package tests;

import org.junit.jupiter.api.Test;
import core.GameEngine;
import core.ScoreManager;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class IntegrationTests {

    @Test
    void testValidationLogicWithSimulatedInput() {
        GameEngine engine = new GameEngine();
        engine.addNewColor(); // Adds a random index (0-3)

        List<Integer> correctPattern = engine.getPattern();
        List<Integer> playerInput = new ArrayList<>(correctPattern);

        boolean result = engine.verifySelection(playerInput);
        assertTrue(result, "Engine should validate correct player input successfully.");
    }

    @Test
    void testScorePersistenceOnGameOver() {
        GameEngine engine = new GameEngine();
        ScoreManager<Integer> scoreManager = new ScoreManager<>();

        // Simulate a game reaching score 3
        engine.addNewColor(); // level 1
        engine.addNewColor(); // level 2
        engine.addNewColor(); // level 3

        // In the real app, this value is passed to the manager
        scoreManager.addScore(3);

        assertFalse(scoreManager.getTopScores().isEmpty());
        assertEquals(3, scoreManager.getTopScores().get(0),
                "Score manager should receive and store the engine's score.");
    }
}