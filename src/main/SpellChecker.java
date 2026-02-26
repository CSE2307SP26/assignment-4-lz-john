package main;

import java.util.ArrayList;

public class SpellChecker {
    private ArrayList<String> wordList;

    public SpellChecker(ArrayList<String> wordList) {
        this.wordList = wordList;
    }

    public int getWordCount() {
        return wordList.size();
    }
}
