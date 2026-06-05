import anagram.Anagram;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import reader.FileReaderKata;

import java.util.List;

public class FileReaderKataTest {

    //add unit test to check the method
    @Test
    public void should_return_array_word_of_words_file() {
        FileReaderKata fileReaderKata= new FileReaderKata();
        List<String> words = fileReaderKata.readAllWordsAsString();
        words.forEach(System.out::println);
    }


}
