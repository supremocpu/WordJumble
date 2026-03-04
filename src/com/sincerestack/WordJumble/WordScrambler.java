package com.sincerestack.WordJumble;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WordScrambler {
    private final ArrayList<Character> originalLetters;
    private StringBuilder scrambledWord;

    WordScrambler() {
        originalLetters = new ArrayList<>();
        scrambledWord = new StringBuilder();
    }

    public ArrayList<Character> createListOfLetters(String word) {
        originalLetters.clear();
        for (int i = 0; i < word.length(); i++) {
            originalLetters.add(word.charAt(i));
        }
        return originalLetters;
    }

    public String scrambleWord(List<Character> originalLetters, String originalWord) {
        scrambledWord = new StringBuilder();
        ArrayList<Character> copy = new ArrayList<>(originalLetters);

        do {
            Collections.shuffle(copy);
            scrambledWord.setLength(0);

            for (Character character : copy) {
                scrambledWord.append(character);
            }

        } while (scrambledWord.toString().equals(originalWord));

        return scrambledWord.toString();
    }
}