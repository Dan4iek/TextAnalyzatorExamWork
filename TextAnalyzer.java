package com.qq.lab2;

import java.util.HashMap;
import java.util.Map;

public class TextAnalyzer {

    public int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        String[] parts = text.trim().split("\\s+");
        int count = 0;
        for (String part : parts) {
            String cleaned = part.replaceAll("[^а-яА-Яa-zA-Z0-9-]", "");
            if (!cleaned.isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }
        String[] sentences = text.split("[.!?]+");
        int count = 0;
        for (String s : sentences) {
            if (!s.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public String findMostFrequentWord(String text) {
        if (text == null || text.trim().isEmpty()) {
            return "";
        }

        Map<String, Integer> freq = new HashMap<>();
        String[] parts = text.trim().split("\\s+");

        for (String part : parts) {
            String cleaned = part
                    .replaceAll("[^а-яА-Яa-zA-Z0-9-]", "")
                    .toLowerCase();
            if (!cleaned.isEmpty()) {
                freq.merge(cleaned, 1, Integer::sum);
            }
        }

        if (freq.isEmpty()) {
            return "";
        }

        String best = null;
        int max = -1;

        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            String word = e.getKey();
            int count = e.getValue();
            if (count > max ||
                    (count == max && (best == null || word.compareTo(best) < 0))) {
                best = word;
                max = count;
            }
        }

        return best != null ? best : "";
    }
}