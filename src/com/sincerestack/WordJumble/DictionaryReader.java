package com.sincerestack.WordJumble;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class DictionaryReader {
    final String path;
    final ArrayList<String> dictionary;

    DictionaryReader(String path) {
        this.path = path;
        this.dictionary = new ArrayList<>();
        loadFile(path, dictionary);
    }

    private void loadFile(String filename, ArrayList<String> dictionary) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    dictionary.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading dictionary file: " + filename);
            System.exit(1);
        }
    }
    public String getRandomWord() {
        Random r = new Random();
        return dictionary.get(r.nextInt(dictionary.size()));
    }

    public ArrayList<String> getDictionary() {
        return dictionary;
    }

    public String getFilePath() {
        return path;
    }
}
