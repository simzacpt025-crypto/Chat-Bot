package com.chatbot;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Main — application entry point.
 *
 * <p>Run this class directly in IntelliJ (green ▶ button) or via Maven:</p>
 * <pre>
 *   mvn package
 *   java -jar target/chat-bot.jar
 * </pre>
 */
public class Main {

    public static void main(String[] args) {

        // Initialise bot
        ChatBot myBot = new ChatBot("PyBot", true);

        // Train
        for (List<String> corpus : Arrays.asList(
                KnowledgeBase.SMALL_TALK,
                KnowledgeBase.MATH_TALK_1,
                KnowledgeBase.MATH_TALK_2)) {
            myBot.train(corpus);
        }

        // Demo queries (mirrors the original Python script)
        System.out.println("--------------------------------");
        System.out.println("=--          " + myBot.getName() + " — Demo Mode           --=");
        System.out.println("---------------------------------\n");

        String[] demoQueries = {
                "hi",
                "I feel awesome today",
                "What's your name?",
                "Show me the pythagorean theorem",
                "Do you know the law of cosines?",
                "what is 12 * 12"
        };

        for (String query : demoQueries) {
            System.out.printf("You : %s%n", query);
            System.out.printf("Bot : %s%n%n", myBot.getResponse(query));
        }

        // ── Interactive mode ─────────────────────────────────────────────────
        System.out.println("------------------");
        System.out.println("  Interactive mode  (type 'quit' to exit)");
        System.out.println("-------------------\n");

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty())            continue;
            if (line.equalsIgnoreCase("quit")) break;

            System.out.printf("Bot : %s%n%n", myBot.getResponse(line));
        }
        scanner.close();
        System.out.println("Goodbye!");
    }
}