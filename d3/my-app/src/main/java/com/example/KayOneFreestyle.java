package com.example;

public class KayOneFreestyle {

    private static final String KAY_ONE_VERSE = "Was ist los? \nGibts nen Rapper mit so krassen Flows? \nIch stell diesen Bastard bloss. \nKay One ist hier am start, junge sag was ist los?";

    private final String artist;
    private final String verse;

    public KayOneFreestyle(String artist, String verse) {
        this.artist = artist;
        this.verse = verse;
    }

    // Der Freestyle von Kay One, fertig vorbereitet.
    public static KayOneFreestyle kayOne() {
        return new KayOneFreestyle("Kay One", KAY_ONE_VERSE);
    }

    // Anzahl Zeilen (Bars) des Verses. Leere Zeilen zählen nicht.
    public int countBars() {
        return verse.split("\n").length;
    }

    // Anzahl Wörter. Wörter sind durch beliebig viele Leerzeichen oder Zeilenumbrüche getrennt.
    public int countWords() {
        return verse.split(" ").length;
    }

    // Anzahl Fragen im Vers (jedes Fragezeichen = eine Frage).
    public int countQuestions() {
        int count = 0;
        for (int i = 0; i < verse.length() - 1; i++) {
            if (verse.charAt(i) == '?') {
                count++;
            }
        }
        return count;
    }

    // Kommt der Künstlername im Vers vor? Gross-/Kleinschreibung spielt keine Rolle.
    public boolean mentionsArtist() {
        return verse.contains(artist);
    }

    // Durchschnittliche Wortlänge in Buchstaben, ohne Satzzeichen.
    public double averageWordLength() {
        String[] words = verse.split(" ");
        int letters = 0;
        for (String word : words) {
            letters += word.length();
        }
        return letters / words.length;
    }

    // Längstes Wort ohne Satzzeichen. Bei Gleichstand gewinnt das erste Wort.
    public String longestWord() {
        String longest = "";
        for (String word : verse.split(" ")) {
            if (word.length() >= longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
}