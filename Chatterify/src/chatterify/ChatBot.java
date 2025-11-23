package chatterify;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * ChatBot class that processes user input and generates responses.
 * Handles game launching logic and maintains conversation context.
 */
public class ChatBot {
    
    private static final List<String> GREETINGS = Arrays.asList(
        "Hello! I am Chatterify.", 
        "Hi there!", 
        "Hey!",
        "Greetings!"
    );
    
    private static final List<String> FAREWELLS = Arrays.asList(
        "Goodbye!", 
        "See you later!", 
        "Have a great day!", 
        "Catch you later!"
    );
    
    private Random random;
    
    public ChatBot() {
        this.random = new Random();
    }
    
    /**
     * Get the welcome message displayed at startup.
     */
    public String getWelcomeMessage() {
        return "Hello! I am Chatterify. I suggest three games for you:\n" +
               "1. Tic Tac Toe\n" +
               "2. Quick Math\n" +
               "3. Guess the Word\n" +
               "Type the game number or name to start!";
    }
    
    /**
     * Process user input and generate appropriate response.
     */
    public ChatBotResponse processInput(String input) {
        String lowerInput = input.toLowerCase().trim();
        
        // Check for greetings
        if (lowerInput.matches(".*(hi|hello|hey|greetings).*")) {
            String greeting = GREETINGS.get(random.nextInt(GREETINGS.size()));
            return new ChatBotResponse(greeting + " " + getWelcomeMessage());
        }
        
        // Check for farewells
        if (lowerInput.matches(".*(bye|goodbye|exit|quit).*")) {
            String farewell = FAREWELLS.get(random.nextInt(FAREWELLS.size()));
            return new ChatBotResponse(farewell);
        }
        
        // Check for Tic Tac Toe
        if (lowerInput.equals("1") || lowerInput.contains("tic") || lowerInput.contains("tac")) {
            return new ChatBotResponse("Great! Let's play Tic Tac Toe!", "tictactoe");
        }
        
        // Check for Quick Math
        if (lowerInput.equals("2") || lowerInput.contains("math") || lowerInput.contains("quick")) {
            return new ChatBotResponse("Awesome! Let's test your math skills!", "quickmath");
        }
        
        // Check for Guess the Word
        if (lowerInput.equals("3") || lowerInput.contains("word") || lowerInput.contains("guess")) {
            return new ChatBotResponse("Perfect! Let's play Guess the Word!", "guessword");
        }
        
        // Default response for unrecognized input
        return new ChatBotResponse(
            "I didn't understand that. Please choose a game:\n" +
            "1. Tic Tac Toe\n" +
            "2. Quick Math\n" +
            "3. Guess the Word"
        );
    }
    
    /**
     * Class to hold chatbot response data.
     */
    public static class ChatBotResponse {
        private String message;
        private String gameType;
        
        public ChatBotResponse(String message) {
            this.message = message;
            this.gameType = null;
        }
        
        public ChatBotResponse(String message, String gameType) {
            this.message = message;
            this.gameType = gameType;
        }
        
        public String getMessage() {
            return message;
        }
        
        public boolean shouldLaunchGame() {
            return gameType != null;
        }
        
        public String getGameType() {
            return gameType;
        }
    }
}
