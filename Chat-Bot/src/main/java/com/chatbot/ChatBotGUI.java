package com.chatbot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Simple Swing GUI for ChatBot
 */
public class ChatBotGUI {

    private ChatBot bot;

    private JFrame frame;
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatBotGUI() {
        // Initialize bot
        bot = new ChatBot("TestBot", true);
        bot.train(KnowledgeBase.SMALL_TALK);
        bot.train(KnowledgeBase.MATH_TALK_1);
        bot.train(KnowledgeBase.MATH_TALK_2);

        // Build UI
        frame = new JFrame(bot.getName() + " Chat");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout());

        inputField = new JTextField();
        sendButton = new JButton("Send");

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        // Add components
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.SOUTH);

        // Events

        // Send button click
        sendButton.addActionListener(e -> sendMessage());

        // Press Enter to send
        inputField.addActionListener(e -> sendMessage());

        // Welcome message
        appendMessage("Bot", "Hello! I'm " + bot.getName() + ". How can I help you?");

        frame.setVisible(true);
    }

    // Send message logic
    private void sendMessage() {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) return;

        appendMessage("You", userText);

        String response = bot.getResponse(userText);
        appendMessage("Bot", response);

        inputField.setText("");
    }

    // Append to chat

    private void appendMessage(String sender, String message) {
        chatArea.append(sender + ": " + message + "\n");
    }

    // Main

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatBotGUI::new);
    }
}