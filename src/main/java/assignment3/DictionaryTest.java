package assignment3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class DictionaryTest {

    private Dictionary dictionary;

    /**
     * Setting up the dictionary beforehand
     */
    @BeforeEach
    void settingUp(){
        dictionary = new Dictionary();
    }

    /**
     * Testing for lowercase only
     */
    @Test
    void testLowerCase(){
        assertTrue(dictionary.isValidWord("apple"), "Lowercase should work");
    }

    /**
     * Testing for Uppercase Only
     */
    @Test
    void testUpperCase(){
        assertTrue(dictionary.isValidWord("APPLE"), "Uppercase should work");
    }
    /**
     * Testing if Numbers are allowed or not
     */
    @Test
    void testNumbers(){
        assertTrue(dictionary.isValidWord("super1"),"Numbers in words should not work");
    }
    /**
     * Testing if symbols are allowed or not
     */
    @Test
    void testSymbols(){
        assertTrue(dictionary.isValidWord("he!lo"),"Symbols Should not work");
    }

    /**
     * Checking if the list is actually random
     */
   @Test
   void testRandomChanges(){
        String word1 = dictionary.getRandomWord();
        String word2 = dictionary.getRandomWord();
        assertNotEquals(word1,word2,"Random should change to another word");
   }

}
