package assignment3;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WordleGameTest {

    private WordleGame game;

    /**
     * Setting up before tests are run
     */
    @BeforeEach
    void settingUp() {
        game = new WordleGame();
        game.startGame();
    }

    /**
     * testing if the game begins with 6 guesses
     */
    @Test
    void testGameGuessesInitially() {
        assertEquals(6, game.getRemainingGuesses(), "Starting game should begin with 6 guesses");
    }

    /**
     * Testing if the game reduces the guesses when user guesses
     */
    @Test
    void testReducingGuesses() {
        int before = game.getRemainingGuesses();
        game.makeGuess("irate");
        int after = game.getRemainingGuesses();
        assertEquals(before - 1, after, "Valid guesses should reduce the guesses by 1");
    }

    /**
     * Testing if the Null Pointer gets throws
     */
    @Test
    void testNullGuess() {
        assertThrows(NullPointerException.class, () -> game.makeGuess(null));
    }

    /**
     * Testing if the game ends if the guess is correct
     */
    @Test
    void testGameOverCorrect() {
        game.makeGuess((game.getSecretWord("ans")));
        assertTrue(game.isGameOver(), "Game should end if correctly guessed");
    }

    /**
     * Testing if the last guess is correct
     */
    @Test
    void testLastGuessIsCorrect() {
        game.makeGuess(game.getSecretWord("ans"));
        assertTrue(game.lastGuessCorrect(), "Last guess is correct");
    }
}