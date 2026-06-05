package reader;

import anagram.Anagram;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

public class FileReaderKata {

    public List<String> readAllWordsAsString() {
        InputStream inputStream = Anagram.class.getClassLoader().getResourceAsStream("words.txt");
        if (inputStream == null) {
            throw new IllegalStateException("Resource words.txt introuvable");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .flatMap(line -> java.util.Arrays.stream(line.trim().split("\\s+")))
                    .filter(word -> !word.isEmpty())
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new IllegalStateException("Erreur de lecture de words.txt", e);
        }
    }
}
