/**
 * Purpose: Gives feedback on guesses made by the player
 * 
 * @author Hans van Lierop, Christopher Saia
 * @version 1
 */

package assignment3;

public class Feedback {
	
    private static final String GREEN  = "\uD83D\uDFE9";
    private static final String YELLOW = "\uD83D\uDFE8";
    private static final String GREY   = "\u2B1B";
	
    
    /**
     * computes the pattern that will be used for each guess
     * @param secret is the word being guessed
     * @param guess is the word guessed by user
     * 
     * @return result which is the combination of squares
     */
    public String getPattern(String secret, String guess) {
        if (secret == null || guess == null) return "";
        secret = secret.toLowerCase();
        guess = guess.toLowerCase();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < 5; i++) {
            char g = i < guess.length() ? guess.charAt(i) : '.';
            char s = i < secret.length() ? secret.charAt(i) : '.';
            if (g == s) result.append(GREEN);
            else if (secret.indexOf(g) >= 0) result.append(YELLOW);
            else result.append(GREY);
        }
        return result.toString();

    }

    /**
	 * Returns if the guess matches the secret
     * @param secret The secret word
     * @param guess The player's guess
     * @return true if the player's guess and the secret word match
     */
	public boolean isCorrect(String secret, String guess) {
		if (secret == null | guess == null)
			return false;
		return secret.equals(guess);
	}
}
