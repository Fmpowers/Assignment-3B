package assignment3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for Assignment 3
 * Author: Your Name
 * Purpose: Test the Dictionary, Feedback, and WordleGame classes
 */
public class AllTests {

    private WordleGame game;
    private Dictionary dict;
    private Feedback feedback;

    @BeforeEach
    void setUp() {
        dict = new Dictionary();
        feedback = new Feedback();
        game = new WordleGame();
    }

    @Test
    void testValidWords() {
        assertTrue(dict.isValidWord("apple"));  // Example, may fail if "apple" not in dictionary
    }

    @Test
    void testRandWords() {
        assertNotNull(dict.getRandomWord());
    }

    @Test
    void testCorrectWords() {
        assertTrue(feedback.isCorrect("sword", "sword"));
    }

    @Test
    void testingPattern() {
        String pattern = feedback.getPattern("apple", "apply");
        assertNotNull(pattern);
    }

    @Test
    void testGuessing() {
        game.makeGuess("sword");
        assertTrue(game.getRemainingGuesses() < 6);
    }

    @Test
    void testNull() {
        assertThrows(IllegalArgumentException.class, () -> game.makeGuess(null));
    }
}
