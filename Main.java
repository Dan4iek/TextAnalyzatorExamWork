package com.qq.lab2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для анализа:");
        String text = scanner.nextLine();

        TextAnalyzer analyzer = new TextAnalyzer();

        int wordCount = analyzer.countWords(text);
        int sentenceCount = analyzer.countSentences(text);
        String mostFrequent = analyzer.findMostFrequentWord(text);

        System.out.println("Количество слов: " + wordCount);
        System.out.println("Количество предложений: " + sentenceCount);
        System.out.println("Самое частое слово: " +
                (mostFrequent.isEmpty() ? "Нет слов" : mostFrequent));

        scanner.close();
    }
}