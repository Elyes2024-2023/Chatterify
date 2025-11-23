package chatterify;

import chatterify.ChatBot.ChatBotResponse;
import chatterify.data.DataManager;
import chatterify.network.QuoteFetcher;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.function.Consumer;

/**
 * Main entry point for the Chatterify chatbot application.
 * Creates a JavaFX GUI with chat interface and mini-game integration.
 */
public class Main extends Application {
    
    private ChatBot chatBot;
    private DataManager dataManager;
    private QuoteFetcher quoteFetcher;
    private TextArea chatDisplay;
    private TextField userInput;
    
    @Override
    public void start(Stage primaryStage) {
        // Initialize components
        chatBot = new ChatBot();
        dataManager = new DataManager();
        quoteFetcher = new QuoteFetcher();
        
        // Create main layout
        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20; -fx-background-color: #f0f0f0;");
        
        // Chat display area
        chatDisplay = new TextArea();
        chatDisplay.setEditable(false);
        chatDisplay.setPrefRowCount(15);
        chatDisplay.setStyle("-fx-font-size: 14px;");
        chatDisplay.setWrapText(true);
        
        // Scroll pane for chat
        ScrollPane scrollPane = new ScrollPane(chatDisplay);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        
        // Input area
        HBox inputBox = new HBox(10);
        userInput = new TextField();
        userInput.setPromptText("Type your message here...");
        userInput.setPrefWidth(Double.MAX_VALUE);
        HBox.setHgrow(userInput, Priority.ALWAYS);
        userInput.setStyle("-fx-font-size: 14px; -fx-padding: 5;");
        
        Button sendButton = new Button("Send");
        sendButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        sendButton.setPrefWidth(100);
        
        inputBox.getChildren().addAll(userInput, sendButton);
        
        // Add components to root
        root.getChildren().addAll(scrollPane, inputBox);
        
        // Set up event handlers
        sendButton.setOnAction(e -> handleUserInput(primaryStage));
        userInput.setOnAction(e -> handleUserInput(primaryStage));
        
        // Create and show scene
        Scene scene = new Scene(root, 600, 600);
        primaryStage.setTitle("Chatterify - Your Chatbot Companion");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        
        // Request focus on input field
        Platform.runLater(() -> userInput.requestFocus());
        
        // Display welcome message
        displayMessage("Chatterify", chatBot.getWelcomeMessage());
    }
    
    private void handleUserInput(Stage primaryStage) {
        String input = userInput.getText().trim();
        if (input.isEmpty()) {
            return;
        }
        
        // Display user message
        displayMessage("You", input);
        userInput.clear();
        
        // Handle chatbot response
        ChatBotResponse response = chatBot.processInput(input);
        displayMessage("Chatterify", response.getMessage());
        
        // Handle game launching
        if (response.shouldLaunchGame()) {
            String gameType = response.getGameType();
            primaryStage.hide(); // Hide main window temporarily
            
            // Launch the appropriate game
            switch (gameType.toLowerCase()) {
                case "tictactoe":
                    launchTicTacToe(primaryStage);
                    break;
                case "quickmath":
                    launchQuickMath(primaryStage);
                    break;
                case "guessword":
                    launchGuessWord(primaryStage);
                    break;
            }
        }
    }
    
    private void launchTicTacToe(Stage stage) {
        chatterify.games.TicTacToe game = new chatterify.games.TicTacToe();
        game.start(new Stage(), () -> {
            // Callback when game ends - show motivational quote
            displayQuote("Tic Tac Toe");
            stage.show();
        });
    }
    
    private void launchQuickMath(Stage stage) {
        chatterify.games.QuickMath game = new chatterify.games.QuickMath();
        game.start(new Stage(), () -> {
            // Callback when game ends - show motivational quote
            displayQuote("Quick Math");
            stage.show();
        });
    }
    
    private void launchGuessWord(Stage stage) {
        chatterify.games.GuessWord game = new chatterify.games.GuessWord();
        game.start(new Stage(), () -> {
            // Callback when game ends - show motivational quote
            displayQuote("Guess the Word");
            stage.show();
        });
    }
    
    private void displayQuote(String gameName) {
        Platform.runLater(() -> {
            displayMessage("Chatterify", "Thanks for playing " + gameName + "!");
            
            // Fetch and display motivational quote
            new Thread(() -> {
                String quote = quoteFetcher.fetchQuote();
                if (quote == null) {
                    quote = quoteFetcher.getFallbackQuote();
                }
                final String finalQuote = quote;
                
                Platform.runLater(() -> {
                    displayMessage("Chatterify", "\nMotivational Quote:\n" + finalQuote + "\n");
                });
            }).start();
        });
    }
    
    private void displayMessage(String sender, String message) {
        chatDisplay.appendText(sender + ": " + message + "\n\n");
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
