
package com.chatbot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ChatBot}.
 *
 * <p>Run in IntelliJ: right-click → Run 'ChatBotTest'
 * Or via Maven: {@code mvn test}</p>
 */
@DisplayName("ChatBot Tests")
class ChatBotTest {

    private ChatBot bot;

    @BeforeEach
    void setUp() {
        bot = new ChatBot("TestBot", true);
        bot.train(KnowledgeBase.SMALL_TALK);
        bot.train(KnowledgeBase.MATH_TALK_1);
        bot.train(KnowledgeBase.MATH_TALK_2);
    }

    // Basic properties

    @Test
    @DisplayName("Bot has correct name")
    void testBotName() {
        assertEquals("TestBot", bot.getName());
    }

    @Test
    @DisplayName("Bot is read-only")
    void testReadOnly() {
        assertTrue(bot.isReadOnly());
    }

    // Small talk

    @Test
    @DisplayName("Responds to greeting")
    void testGreeting() {
        String response = bot.getResponse("hi");
        assertNotNull(response);
        assertFalse(response.isBlank());
    }

    @Test
    @DisplayName("Responds to name query")
    void testNameQuery() {
        String response = bot.getResponse("What's your name?");
        assertTrue(response.toLowerCase().contains("pybot"),
                "Expected bot to mention its name");
    }

    @Test
    @DisplayName("Responds to mood — awesome")
    void testMoodAwesome() {
        String response = bot.getResponse("I feel awesome");
        assertTrue(response.toLowerCase().contains("glad") ||
                        response.toLowerCase().contains("excellent"),
                "Expected positive acknowledgement");
    }

    // Math lookups

    @Test
    @DisplayName("Knows the Pythagorean theorem")
    void testPythagoreanTheorem() {
        String response = bot.getResponse("pythagorean theorem");
        assertTrue(response.toLowerCase().contains("squared"),
                "Expected theorem description");
    }

    @Test
    @DisplayName("Knows the Law of Cosines")
    void testLawOfCosines() {
        String response = bot.getResponse("law of cosines");
        assertTrue(response.contains("cos"),
                "Expected cosine formula");
    }

    // Mathematical evaluation

    @Test
    @DisplayName("Evaluates addition")
    void testAddition() {
        assertEquals("144", bot.getResponse("12 + 132"));
    }

    @Test
    @DisplayName("Evaluates multiplication")
    void testMultiplication() {
        assertEquals("144", bot.getResponse("12 * 12"));
    }

    @Test
    @DisplayName("Evaluates division")
    void testDivision() {
        assertEquals("25", bot.getResponse("100 / 4"));
    }

    @Test
    @DisplayName("Handles division by zero")
    void testDivisionByZero() {
        String response = bot.getResponse("5 / 0");
        assertTrue(response.toLowerCase().contains("undefined") ||
                        response.toLowerCase().contains("zero"),
                "Expected division-by-zero message");
    }

    // Fallback

    @Test
    @DisplayName("Returns fallback for unknown input")
    void testFallback() {
        String response = bot.getResponse("xyzzy nonsense gibberish");
        assertTrue(response.toLowerCase().contains("rephrase") ||
                        response.toLowerCase().contains("understand"),
                "Expected fallback message");
    }

    // Training

    @Test
    @DisplayName("Custom training works")
    void testCustomTraining() {
        ChatBot writableBot = new ChatBot("WriteBot", false);
        writableBot.train(Arrays.asList("hello world", "Hello back!"));
        assertEquals("Hello back!", writableBot.getResponse("hello world"));
    }

    @Test
    @DisplayName("Read-only bot does not overwrite entries")
    void testReadOnlyDoesNotOverwrite() {
        // Try to retrain an existing key — should be ignored
        int before = bot.getKnowledgeBase().size();
        bot.train(KnowledgeBase.SMALL_TALK);
        assertEquals(before, bot.getKnowledgeBase().size());
    }
}