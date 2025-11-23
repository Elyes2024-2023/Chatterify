package chatterify.games;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.*;

/**
 * Guess the Word game where the player tries to guess letters.
 */
public class GuessWord {
    
    private static final String[] WORDS = {
        "java", "coding", "game", "fun", "chatter", "programming",
        "computer", "software", "debugging", "algorithm", "variable",
        "function", "object", "class", "method", "interface"
    };
    
    private String targetWord;
    private char[] displayWord;
    private Set<Character> guessedLetters = new HashSet<>();
    private int incorrectGuesses = 0;
    private static final int MAX_INCORRECT_GUESSES = 7;
    
    private Label wordLabel;
    private Label guessedLabel;
    private TextField letterField;
    private Button guessButton;
    private Button backButton;
    private Stage stage;
    private Runnable onGameEnd;
    
    public void start(Stage primaryStage, Runnable onEndCallback) {
        this.onGameEnd = onEndCallback;
        this.stage = primaryStage;
        primaryStage.setTitle("Guess the Word - Chatterify");
        
        // Select random word
        Random random = new Random();
        targetWord = WORDS[random.nextInt(WORDS.length)];
        displayWord = new char[targetWord.length()];
        Arrays.fill(displayWord, '_');
        
        VBox root = new VBox(20);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");
        
        Label titleLabel = new Label("Guess the Word");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        wordLabel = new Label(String.valueOf(displayWord));
        wordLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-letter-spacing: 8px;");
        
        guessedLabel = new Label("Guessed letters: ");
        guessedLabel.setStyle("-fx-font-size: 14px;");
        
        Label instructionLabel = new Label("Enter a letter:");
        instructionLabel.setStyle("-fx-font-size: 14px;");
        
        letterField = new TextField();
        letterField.setPromptText("Enter a letter...");
        letterField.setPrefWidth(150);
        letterField.setMaxWidth(150);
        
        guessButton = new Button("Guess Letter");
        guessButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        guessButton.setOnAction(e -> handleGuess());
        
        backButton = new Button("Back to Chat");
        backButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setOnAction(e -> {
            primaryStage.close();
            onGameEnd.run();
        });
        
        root.getChildren().addAll(titleLabel, wordLabel, guessedLabel, 
                                new Label(), instructionLabel, letterField, 
                                guessButton, backButton);
        
        Scene scene = new Scene(root, 400, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    
    private void handleGuess() {
        String input = letterField.getText().trim().toLowerCase();
        letterField.clear();
        
        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            guessedLabel.setText("Please enter a single letter!");
            return;
        }
        
        char letter = input.charAt(0);
        
        if (guessedLetters.contains(letter)) {
            guessedLabel.setText("You already guessed that letter!");
            return;
        }
        
        guessedLetters.add(letter);
        
        boolean found = false;
        for (int i = 0; i < targetWord.length(); i++) {
            if (targetWord.charAt(i) == letter) {
                displayWord[i] = letter;
                found = true;
            }
        }
        
        if (!found) {
            incorrectGuesses++;
            guessedLabel.setText("Incorrect! Remaining attempts: " + (MAX_INCORRECT_GUESSES - incorrectGuesses));
            guessedLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: red; -fx-font-weight: bold;");
        } else {
            guessedLabel.setText("Correct!");
            guessedLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: green; -fx-font-weight: bold;");
        }
        
        wordLabel.setText(String.valueOf(displayWord));
        
        // Update guessed letters display
        updateGuessedLetters();
        
        // Check for win or loss
        boolean wordComplete = true;
        for (char c : displayWord) {
            if (c == '_') {
                wordComplete = false;
                break;
            }
        }
        
        if (wordComplete) {
            showWinMessage();
        } else if (incorrectGuesses >= MAX_INCORRECT_GUESSES) {
            showLoseMessage();
        }
    }
    
    private void updateGuessedLetters() {
        StringBuilder sb = new StringBuilder("Guessed letters: ");
        boolean first = true;
        for (char c : guessedLetters) {
            if (!first) sb.append(", ");
            sb.append(c);
            first = false;
        }
        String currentText = guessedLabel.getText();
        if (!currentText.startsWith("Incorrect!") && !currentText.startsWith("Correct!")) {
            guessedLabel.setText(sb.toString());
            guessedLabel.setStyle("-fx-font-size: 14px;");
        }
    }
    
    private void showWinMessage() {
        VBox resultRoot = new VBox(20);
        resultRoot.setStyle("-fx-padding: 30; -fx-alignment: center;");
        
        Label resultLabel = new Label("Congratulations!");
        resultLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: green;");
        
        Label wordLabel = new Label("The word was: " + targetWord.toUpperCase());
        wordLabel.setStyle("-fx-font-size: 20px;");
        
        Label messageLabel = new Label("You won!");
        messageLabel.setStyle("-fx-font-size: 18px;");
        
        Button finishButton = new Button("Back to Chat");
        finishButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        finishButton.setOnAction(e -> {
            stage.close();
            onGameEnd.run();
        });
        
        resultRoot.getChildren().addAll(resultLabel, wordLabel, messageLabel, finishButton);
        
        Scene resultScene = new Scene(resultRoot, 400, 300);
        stage.setScene(resultScene);
    }
    
    private void showLoseMessage() {
        VBox resultRoot = new VBox(20);
        resultRoot.setStyle("-fx-padding: 30; -fx-alignment: center;");
        
        Label resultLabel = new Label("Game Over!");
        resultLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: red;");
        
        Label wordLabel = new Label("The word was: " + targetWord.toUpperCase());
        wordLabel.setStyle("-fx-font-size: 20px;");
        
        Label messageLabel = new Label("Better luck next time!");
        messageLabel.setStyle("-fx-font-size: 18px;");
        
        Button finishButton = new Button("Back to Chat");
        finishButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        finishButton.setOnAction(e -> {
            stage.close();
            onGameEnd.run();
        });
        
        resultRoot.getChildren().addAll(resultLabel, wordLabel, messageLabel, finishButton);
        
        Scene resultScene = new Scene(resultRoot, 400, 300);
        stage.setScene(resultScene);
    }
}
