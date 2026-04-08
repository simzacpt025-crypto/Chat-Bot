package com.chatbot;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatBot {

    private final String name;
    private final boolean readOnly;

    /** Normalised prompt → response */
    private final Map<String, String> knowledgeBase = new LinkedHashMap<>();

    public ChatBot(String name, boolean readOnly) {
        this.name = name;
        this.readOnly = readOnly;
    }

    // Training

    public void train(List<String> pairs) {
        for (int i = 0; i + 1 < pairs.size(); i += 2) {
            String key = normalise(pairs.get(i));
            String value = pairs.get(i + 1);

            if (!readOnly || !knowledgeBase.containsKey(key)) {
                knowledgeBase.put(key, value);
            }
        }
    }

    // Response

    public String getResponse(String input) {
        String norm = normalise(input);

        // 1. Exact match
        if (knowledgeBase.containsKey(norm)) {
            return injectName(knowledgeBase.get(norm));
        }

        // 2. Mathematical evaluation
        String mathResult = tryMath(norm);
        if (mathResult != null) return mathResult;

        // 3. Best partial match (keyword overlap)
        String[] inputWords = norm.split("\\s+");
        String best = null;
        int bestScore = 0;

        for (Map.Entry<String, String> entry : knowledgeBase.entrySet()) {
            int score = overlap(inputWords, entry.getKey().split("\\s+"));
            if (score > bestScore) {
                bestScore = score;
                best = entry.getValue();
            }
        }

        return (best != null && bestScore > 0)
                ? injectName(best)
                : "I'm not sure I understand. Could you rephrase that?";
    }

    // Getters

    public String getName() {
        return name;
    }

    public boolean isReadOnly() {
        return readOnly;
    }

    public Map<String, String> getKnowledgeBase() {
        return Collections.unmodifiableMap(knowledgeBase);
    }

    // Helpers

    /** Lowercase, strip punctuation (but KEEP math operators), trim. */
    private String normalise(String s) {
        return s.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9+\\-*/\\s]", "")
                .trim();
    }

    /** Replace placeholder with bot name */
    private String injectName(String response) {
        return response.replace("{name}", name);
    }

    /** Count shared words */
    private int overlap(String[] a, String[] b) {
        Set<String> setB = new HashSet<>(Arrays.asList(b));
        int count = 0;
        for (String w : a) {
            if (setB.contains(w)) count++;
        }
        return count;
    }

    /** Evaluate simple math expressions */
    private String tryMath(String input) {
        Matcher m = Pattern
                .compile("(-?\\d+\\.?\\d*)\\s*([+\\-*/])\\s*(-?\\d+\\.?\\d*)")
                .matcher(input);

        if (!m.find()) return null;

        double a = Double.parseDouble(m.group(1));
        double b = Double.parseDouble(m.group(3));
        char op = m.group(2).charAt(0);

        double result;
        switch (op) {
            case '+': result = a + b; break;
            case '-': result = a - b; break;
            case '*': result = a * b; break;
            case '/':
                if (b == 0) return "Division by zero is undefined.";
                result = a / b;
                break;
            default: return null;
        }

        return (result == Math.floor(result) && !Double.isInfinite(result))
                ? String.valueOf((long) result)
                : String.valueOf(result);
    }
}