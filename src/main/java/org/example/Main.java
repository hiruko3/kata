package org.example;

import anagram.Anagram;
import reader.FileReaderKata;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
        Anagram anagram = new Anagram("coverage");
        FileReaderKata fileReaderKata = new FileReaderKata();
        List<String> words = fileReaderKata.readAllWordsAsString();
        List<String> res = new ArrayList<>();
        long start = System.currentTimeMillis();
        for (int i = 0; i < words.size(); i++) {
            String word1 = words.get(i).trim(); // le premier anagram est le 6eme mot i=5
            for (int j = i + 1; j < words.size(); j++) {
                String word2 = words.get(j);
                if (anagram.isPairAnagram(word1, word2)) {
                    res.add(word1);
                    res.add(word2);
                }
            }

        }
        long finish = System.currentTimeMillis();
        System.out.println(res);
        System.out.println("slow : " + (finish - start));

        Anagram anagramOpti = new Anagram("coverage");
        FileReaderKata fileReaderKata2 = new FileReaderKata();
        List<String> words2 = fileReaderKata2.readAllWordsAsString();
        List<String> res2 = new ArrayList<>();
        long startOpti = System.currentTimeMillis();
        for (int i = 0; i < words2.size(); i++) {
            String word1 = words2.get(i);
            // le premier anagram est le 6eme mot i=5
            if (anagramOpti.isAnagramAndSubtractLetter(word1)) {
                // j est l'index suivant i
                for (int j = i + 1; j < words2.size(); j++) {
                    String word2 = words2.get(j);
                    if (anagramOpti.isPairAnagram(word1, word2)) {
                        res2.add(word1);
                        res2.add(word2);
                    }
                }
            }
        }
        long finishOpti = System.currentTimeMillis();
        System.out.println(res2);
        System.out.println("opti : " + (finishOpti - startOpti));
    }
}
