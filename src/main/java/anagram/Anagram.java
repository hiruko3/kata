package anagram;

import java.util.HashMap;
import java.util.Map;

public class Anagram {


    private final String word;

    private Map<Character, Integer> occurencyAnagramLetter = new HashMap<>();

    public Anagram(String word) {
        this.word = word;
        this.buildLetterOccurrence();
    }

    public String getAnagram() {
        return this.word;
    }

    public void buildLetterOccurrence() {
        Map<Character, Integer> countLetters = new HashMap<>();
        String anagram = this.getAnagram();
        for (char letter : anagram.toCharArray()) {
            countLetters.merge(letter, 1, Integer::sum);
        }
        this.occurencyAnagramLetter = countLetters;
    }

    public boolean isAnagramAndSubtractLetter(String subWord) {
        // On travaille sur une copie pour éviter toute mutation en cas d'échec
        Map<Character, Integer> tempCopy = new HashMap<>(this.occurencyAnagramLetter);
        for (char letter : subWord.toCharArray()) {
            Integer count = tempCopy.get(letter);
            if (count == null || count == 0) {
                return false; // lettre absente ou épuisée : on n'applique aucun changement
            }
            tempCopy.put(letter, count - 1);
        }
        // Tous les caractères étaient disponibles : on applique la soustraction
        this.occurencyAnagramLetter = tempCopy;
        return true;
    }

    public Map<Character, Integer> getOccurencyAnagramLetter() {
        return occurencyAnagramLetter;
    }

    public Boolean isPairAnagram(String anagram1, String anagram2) {
        // optimisation vu avec l'équipe pour enlever directement une paire trop grande (peut être aussi présent dans le isAnagramAndSubtractLetter()
        if (anagram1.length() + anagram2.length() > this.word.length()) {
            return false;
        }
        this.isAnagramAndSubtractLetter(anagram1);
        this.isAnagramAndSubtractLetter(anagram2);
        boolean res = this.occurencyAnagramLetter.values().stream().reduce(0, Integer::sum) == 0;
        //reset occurrence for next computation since we found the first pair
        buildLetterOccurrence();
        return res;
    }
}
