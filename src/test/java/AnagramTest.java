import anagram.Anagram;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import reader.FileReaderKata;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramTest {

    // Approche TDD on commence par une toute petite étape
    @Test
    public void should_define_anagram_word() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertEquals("documenting", anagram.getAnagram());
    }

    @Test
    public void should_define_anagram_word_other() {
        Anagram anagram = new Anagram("other");
        Assertions.assertEquals("other", anagram.getAnagram());
    }

    @Test
    public void should_count_ocurrency_letter() {
        Anagram anagram = new Anagram("documenting");
        Map<Character, Integer> result = new HashMap<>();
        result.put('d', 1);
        result.put('o', 1);
        result.put('c', 1);
        result.put('u', 1);
        result.put('m', 1);
        result.put('e', 1);
        result.put('n', 2);
        result.put('t', 1);
        result.put('i', 1);
        result.put('g', 1);

        Assertions.assertEquals(result, anagram.getOccurencyAnagramLetter());
    }

    // TDD : babystep -> test ko -> test ok -> refactoring -> babystep

    @Test
    public void should_return_true_if_word_is_anagram() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("done"));
    }

    @Test
    public void should_return_true_if_word_is_anagram_2() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("count"));
    }

    @Test
    public void should_return_true_if_word_is_anagram_coverage() {
        Anagram anagram = new Anagram("coverage");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("cover"));
    }

    @Test
    public void should_return_false_if_word_is_not_anagram() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertFalse(anagram.isAnagramAndSubtractLetter("a"));
    }

    @Test
    public void should_return_true_if_word_is_anagram_3() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("comet"));
    }

    @Test
    public void should_return_true_if_anagram() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("done"));
        Assertions.assertFalse(anagram.isAnagramAndSubtractLetter("count"));
    }

    @Test
    public void should_return_true_if_second_anagram_2_without_reuse_letter_already_used() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("done"));
        Assertions.assertFalse(anagram.isAnagramAndSubtractLetter("duet"));
    }

    @Test
    public void should_return_true_if_2_anagram_distinct() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("done"));
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("cumting"));
    }

    @Test
    public void should_return_true_if_2_anagram_distinct_2() {
        Anagram anagram = new Anagram("documenting");
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("done"));
        Assertions.assertTrue(anagram.isAnagramAndSubtractLetter("cumt"));
    }

    @Test
    public void should_reset_occurence_letter_after_searching_pair() {
        Anagram anagram = new Anagram("documenting");
        String anagram1 = "docu";
        // c'est un mock le texte c'est pas grave le mot n'existe pas
        String anagram2 = "mentinazdg";
        // je n'utilise pas toutes les lettres de documenting
        anagram.isPairAnagram(anagram1, anagram2);
        Assertions.assertEquals(2, anagram.getOccurencyAnagramLetter().get('n'));
    }


    // documenting -> 'done' / 'cumt' sont bien 2 anagrammes du mot -> maintenant on veut vérifier qu'ils utilisent toutes les lettres
    // de documenting -> là c'est faut cette paire n'utilise pas toutes les lettres de documenting
    @Test
    public void should_return_true_pair_anagram_use_all_letter() {
        Anagram anagram = new Anagram("documenting");
        String anagram1 = "done";
        // c'est un mock le texte c'est pas grave le mot n'existe pas
        String anagram2 = "cumting";
        Assertions.assertTrue(anagram.isPairAnagram(anagram1, anagram2));
    }

    @Test
    public void should_return_false_pair_anagram_use_not_all_letter() {
        Anagram anagram = new Anagram("documenting");
        String anagram1 = "done";
        // c'est un mock le texte c'est pas grave le mot n'existe pas
        String anagram2 = "cuting";
        // je n'utilise pas toutes les lettres de documenting
        Assertions.assertFalse(anagram.isPairAnagram(anagram1, anagram2));
    }


    @Test
    public void should_return_false_if_length_of_2_words_superior_anagram() {
        Anagram anagram = new Anagram("documenting");
        String anagram1 = "largetestteataefaefaefaef";
        // c'est un mock le texte c'est pas grave le mot n'existe pas
        String anagram2 = "cuting";
        // je n'utilise pas toutes les lettres de documenting
        Assertions.assertFalse(anagram.isPairAnagram(anagram1, anagram2));
    }

    @Test
    public void sould_return_first_pair_anagram_into_file() {
        Anagram anagram = new Anagram("documenting");
        List<String> words = List.of("duet", "comning", "docu", "aaaa", "bbbbb", "azdazdazdazdazdazd", "docuz", "menting");
        for (int i = 0; i < words.size(); i++) {
            String word1 = words.get(i); // le premier anagram est le 6eme mot i=5
            if (anagram.isAnagramAndSubtractLetter(word1)) {
                // j est l'index suivant i
                for (int j = i + 1; j < words.size(); j++) {
                    String word2 = words.get(j);
                    System.out.println(word1 + " " + word2 + " is pair : " + anagram.isPairAnagram(word1, word2));
                    anagram.isAnagramAndSubtractLetter(word2);
                    if (anagram.isPairAnagram(word1, word2)) {
                        Assertions.assertEquals("duet", word1);
                        Assertions.assertEquals("comning", word2);
                        return;
                    }
                }
            }
        }
    }

    @Test
    public void sould_return_all_anagram_into_file() {
        Anagram anagram = new Anagram("documenting");
        List<String> resToCheck = List.of("duet", "comning", "docu", "menting");
        List<String> res = new ArrayList<>();
        List<String> words = List.of("duet", "comning", "docu", "aaaa", "bbbbb", "azdazdazdazdazdazd", "menting");
        for (int i = 0; i < words.size(); i++) {
            String word1 = words.get(i); // le premier anagram est le 6eme mot i=5
            for (int j = i + 1; j < words.size(); j++) {
                String word2 = words.get(j);
                if (anagram.isPairAnagram(word1, word2)) {
                    res.add(word1);
                    res.add(word2);
                }
            }
        }
        Assertions.assertEquals(resToCheck, res);
    }

    @Test
    public void sould_return_all_anagram_cross_into_file() {
        Anagram anagram = new Anagram("documenting");
        List<String> resToCheck = List.of("duet", "comning", "docu", "menting");
        List<String> res = new ArrayList<>();
        List<String> words = List.of("duet", "docu", "aaaa", "bbbbb", "azdazdazdazdazdazd", "comning", "menting");
        for (int i = 0; i < words.size(); i++) {

            String word1 = words.get(i); // le premier anagram est le 6eme mot i=5
            System.out.println("word anagram : " + word1);
            if (anagram.isAnagramAndSubtractLetter(word1)) {
                System.out.println("first anagram : " + word1);
                // j est l'index suivant i
                for (int j = i + 1; j < words.size(); j++) {
                    String word2 = words.get(j);
                    if (anagram.isPairAnagram(word1, word2)) {
                        res.add(word1);
                        res.add(word2);
                    }
                }
            }
        }
        Assertions.assertEquals(resToCheck, res);
    }

    @Test
    public void sould_return_all_anagram_cross_into_file_complex() {
        Anagram anagram = new Anagram("documenting");
        List<String> resToCheck = List.of("duet", "comning", "docu", "menting", "docing","tumen" );
        List<String> res = new ArrayList<>();
        List<String> words = List.of("duet", "docu", "aaaa", "docing", "bbbbb", "azdazdazdazdazdazd", "comning", "tumen","menting");
        for (int i = 0; i < words.size(); i++) {

            String word1 = words.get(i); // le premier anagram est le 6eme mot i=5
            System.out.println("word anagram : " + word1);
            if (anagram.isAnagramAndSubtractLetter(word1)) {
                System.out.println("first anagram : " + word1);
                // j est l'index suivant i
                for (int j = i + 1; j < words.size(); j++) {
                    String word2 = words.get(j);
                    if (anagram.isPairAnagram(word1, word2)) {
                        res.add(word1);
                        res.add(word2);
                    }
                }
            }
        }
        Assertions.assertEquals(resToCheck, res);
    }

    @Test
    public void solution() {
        Anagram anagram = new Anagram("coverage");
        System.out.println("occurence anagram : " + anagram.getOccurencyAnagramLetter());

        List<String> res = new ArrayList<>();
        FileReaderKata fileReaderKata = new FileReaderKata();
        List<String> words = fileReaderKata.readAllWordsAsString();
        for (int i = 0; i < words.size(); i++) {
            String word1 = words.get(i); // le premier anagram est le 6eme mot i=5
            System.out.println("word anagram : " + word1);
            if (anagram.isAnagramAndSubtractLetter(word1)) {
                System.out.println("first anagram : " + word1);
                // j est l'index suivant i
                for (int j = i + 1; j < words.size(); j++) {
                    String word2 = words.get(j);
                    if (anagram.isPairAnagram(word1, word2)) {
                        res.add(word1);
                        res.add(word2);
                    }
                }
            }
        }
       System.out.println(res);
    }


}
