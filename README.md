# Chat-Bot 🤖

A lightweight Java chatbot inspired by Python's ChatterBot.
Built as a proper **IntelliJ IDEA + Maven** project with JUnit 5 tests.

## 📁 Project Structure

```
Chat-Bot/
├── .idea/
│   ├── compiler.xml
│   ├── misc.xml
│   └── runConfigurations/
│       └── Run_ChatBot.xml
├── src/
│   ├── main/java/com/chatbot/
│   │   ├── ChatBot.java
│   │   ├── KnowledgeBase.java
│   │   └── Main.java
│   └── test/java/com/chatbot/
│       └── ChatBotTest.java
├── .gitignore
├── LICENSE
├── README.md
└── pom.xml
```

## 🚀 Opening in IntelliJ IDEA

1. File → Open → select the Chat-Bot folder
2. IntelliJ detects pom.xml and imports Maven automatically
3. Wait for dependencies to download
4. Open Main.java and click the green ▶ button

## ▶️ Running via Maven

```bash
mvn package
java -jar target/chat-bot.jar
```

## 🧪 Tests

Right-click ChatBotTest.java → Run, or: mvn test
