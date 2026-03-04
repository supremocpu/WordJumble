package com.sincerestack.WordJumble;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class WordJumble {
    public static String userWord;
    private String guess;
    private int tries;
    private final Scanner userInput;
    private final List<Character> lettersOfWord;

    WordJumble() {
        userInput = new Scanner(System.in);
        WordScrambler wordScrambler = new WordScrambler();
        DictionaryReader dictionaryReader = new DictionaryReader("src\\SimpleWords.txt");

        selectWord(dictionaryReader);
        displayHelpMenu();

        lettersOfWord = wordScrambler.createListOfLetters(userWord);
        System.out.println("This is the scrambled word: " + wordScrambler.scrambleWord(lettersOfWord, userWord) + "\n");

        startGameLoop(wordScrambler);
    }
    private void selectWord(DictionaryReader dictionaryReader) {
        while (true) {
            try {
                System.out.print("Enter (1) to input a word or (2) for a random word: ");
                int option = userInput.nextInt();
                //clears
                userInput.nextLine();

                if (option == 1) {
                    System.out.print("Give me a word to scramble: ");
                    userWord = userInput.next().toLowerCase();
                    break;
                } else if (option == 2) {
                    userWord = dictionaryReader.getRandomWord().toLowerCase();
                    System.out.println("Random Word Selected!");
                    break;
                } else {
                    System.out.println("Invalid Option, please try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid option (1 or 2)");
                userInput.nextLine();
            }
        }
    }

    private void startGameLoop(WordScrambler wordScrambler) {
        while (true) {
            askForGuess();

            if (guess.equals(userWord)) {
                tries++;
                System.out.println("Correct you guessed the word | Attempts: " + tries);
                break;
            } else if (guess.equals("--help")) {
                displayHelpMenu();
                userInput.nextLine();
            } else if (guess.equals("--rescramble")) {
                System.out.print("The scrambled word is now: " + wordScrambler.scrambleWord(lettersOfWord, userWord) + "\n");
            } else if (guess.equals("--quit")) {
                System.out.println("The word was --> " + userWord + " | attempts before quitting --> " + tries);
                break;
            } else {
                tries++;
                System.out.println(guess + " was wrong!");
            }
        }
    }


    private void displayHelpMenu() {
        String help = """
                HELP MENU:
                --help | Re-displays the help menu
                --rescramble | Reshuffles the scrambled word
                --quit | Shows the correct word and exits
                """;
        System.out.println(help);
    }

    private void askForGuess() {
        System.out.print("Guess the word: ");
        guess = userInput.next().toLowerCase();
    }
}
