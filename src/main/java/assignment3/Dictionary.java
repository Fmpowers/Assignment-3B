/**
 * Purpose: Generate random words from a list, check if guesses are valid
 * 
 * @author Hans van Lierop, Christopher Saia
 * @version 1
 */
package assignment3;

import java.time.LocalTime;
import java.util.Random;

public class Dictionary {

	private final String[] words = {
			"apple", "these", "super", "paint", "clean",
			"jesty", "apply", "wrong", "curry", "drain",
			"slain", "sword", "irate", "crazy", "close"
	};
	private final Random rand = new Random();
	public Dictionary() {
		
	}
	
	/**
	 * Determine if a word is a valid guess
	 * 
	 * @param word The word to be checked
	 * @return true if the word is valid, false if not
	 */
	public boolean isValidWord(String word) {
		if (word == null) return false;
		for (char b : word.toCharArray()){
			if (!Character.isLetter(b))
				return false;
		}
		return true;
	}
	
	/**
	 * Get random word from words array
	 * 
	 * @return Random string from the array
	 */
	public String getRandomWord() {
		return words[rand.nextInt(words.length)];
	}
}
