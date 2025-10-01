package com.example.a2praktikosdarbas.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextCounter {
    public static int getCharsCount(String input) {
        return input.length();
    }
    public static int getWordsCount(String input) {
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < input.length(); i++) {
            char x = input.charAt(i);
            if (Character.isLetter(x)) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }
    public static int getSentencesCount (String input){
        Pattern sentencePattern = Pattern.compile("[^.]+");
        Matcher matcher = sentencePattern.matcher(input);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }
    public static int getNumbersCount(String input){
        int count = 0;
        String[] parts = input.trim().split("\\s+");
        for (String part : parts) {
            if (part.matches("\\d+")) {count++;}
        }
        return count;
    }
}
