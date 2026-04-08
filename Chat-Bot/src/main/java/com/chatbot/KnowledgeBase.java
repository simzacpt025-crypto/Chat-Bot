package com.chatbot;

import java.util.Arrays;
import java.util.List;

/**
 * Predefined training data for ChatBot.
 * Each list follows:
 * [prompt, response, prompt, response, ...]
 */
public final class KnowledgeBase {

    private KnowledgeBase() {
        // Prevent instantiation
    }

    // Small Talk

    public static final List<String> SMALL_TALK = Arrays.asList(
            "hi", "Hello!",
            "hello", "Hi there!",
            "hey", "Hey!",
            "how are you", "I'm doing great, thanks for asking!",
            "what's your name", "My name is {name}",
            "who are you", "I'm {name}, your friendly chatbot.",
            "good morning", "Good morning!",
            "good evening", "Good evening!"
    );

    // Mood / Sentiment

    public static final List<String> MATH_TALK_1 = Arrays.asList(
            "i feel awesome", "That's excellent to hear!",
            "i feel great", "Glad you're feeling great!",
            "i feel good", "Nice! Keep it up!",
            "i feel bad", "I'm sorry to hear that.",
            "i feel sad", "I hope things get better soon."
    );

    // Math Knowledge (descriptive, not evaluation)

    public static final List<String> MATH_TALK_2 = Arrays.asList(
            "pythagorean theorem", "In a right triangle, a squared plus b squared equals c squared.",
            "law of cosines", "c squared equals a squared plus b squared minus 2ab cos(C).",
            "area of circle", "The area of a circle is pi times r squared.",
            "quadratic formula", "x equals negative b plus or minus square root of b squared minus 4ac over 2a."
    );
}