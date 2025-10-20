package assignment3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FeedbackTest {
    private Feedback feedback;

    /**
     * Setting up the Feedback class
     */
    @BeforeEach
    void settingUp(){
        feedback = new Feedback();
    }
    /**
     * Checking if the word is correct
     */
    @Test
    void testCorrect(){
        assertTrue(feedback.isCorrect("apple","apple"), "Same Match should be correct");
    }
    /**
     * Testing if the word is incorrect
     */
    @Test
    void testIncorrect(){
        assertFalse(feedback.isCorrect("apply","apple"),"Different words should be incorrect");
    }
    /**
     * Checking the pattern if its the correct length
     */
    @Test
    void testLengthOfPattern(){
        String pattern = feedback.getPattern("sword","swipe");
        assertEquals(5, pattern.length()/2,"Pattern should be 5 squares");
    }


}

