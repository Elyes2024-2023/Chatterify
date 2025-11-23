package chatterify.games;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Quick Math game that tests the player's arithmetic skills.
 * Generates random addition or subtraction questions.
 */
public class QuickMath {
    
    private Random random = new Random();
    private int score = 0;
    private int questionNumber = 0;
    private int correctAnswer;
    private Label questionLabel;
    private TextField answerField;
    private Button submitButton;
    private Button backButton;
    private Stage stage;
    private Runnable onGameEnd;
    
    public void start(Stage primaryStage, Runnable onEndCallback) {
        this.onGameEnd = onEndCallback;
        this.stage = primaryStage;
        primaryStage.setTitle("Quick Math - Chatterify");
        
        VBox root = new VBox(20);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");
        
        Label titleLabel = new Label("Quick Math Challenge");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        questionLabel = new Label();
        questionLabel.setStyle("-fx-font-size: 18px;");
        
        answerField = new TextField();
        answerField.setPromptText("Enter your answer...");
        answerField.setPrefWidth(200);
        
        submitButton = new Button("Submit Answer");
        submitButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        submitButton.setOnAction(e -> handleSubmit());
        
        backButton = new Button("Back to Chat");
        backButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setOnAction(e -> {
            primaryStage.close();
            onGameEnd.run();
        });
        
        root.getChildren().addAll(titleLabel, questionLabel, answerField, submitButton, backButton);
        
        Scene scene = new Scene(root, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        
        generateNewQuestion();
    }
    
    
    private void generateNewQuestion() {
        questionNumber++;
        int num1 = random.nextInt(100) + 1;
        int num2 = random.nextInt(100) + 1;
        
        boolean isAddition = random.nextBoolean();
        
        if (isAddition) {
            correctAnswer = num1 + num2;
            questionLabel.setText("Question " + questionNumber + ": " + num1 + " + " + num2 + " = ?");
        } else {
            // Ensure positive result for subtraction
            int larger = Math.max(num1, num2);
            int smaller = Math.min(num1, num2);
            correctAnswer = larger - smaller;
            questionLabel.setText("Question " + questionNumber + ": " + larger + " - " + smaller + " = ?");
        }
        
        answerField.clear();
        
        if (questionNumber > 5) {
            showFinalScore();
        }
    }
    
    private void handleSubmit() {
        try {
            int userAnswer = Integer.parseInt(answerField.getText().trim());
            
            if (userAnswer == correctAnswer) {
                score++;
                questionLabel.setText("Correct! " + questionLabel.getText());
                questionLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: green; -fx-font-weight: bold;");
            } else {
                questionLabel.setText("Wrong! Correct answer was " + correctAnswer);
                questionLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: red; -fx-font-weight: bold;");
            }
            
            // Wait a bit, then generate next question or show final score
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    Platform.runLater(() -> {
                        if (questionNumber < 5) {
                            generateNewQuestion();
                        } else {
                            showFinalScore();
                        }
                    });
                }
            }, 1500);
        } catch (NumberFormatException e) {
            questionLabel.setText("Please enter a valid number!");
            questionLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: red;");
        }
    }
    
    private void showFinalScore() {
        VBox resultRoot = new VBox(20);
        resultRoot.setStyle("-fx-padding: 30; -fx-alignment: center;");
        
        Label resultLabel = new Label("Game Over!");
        resultLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        Label scoreLabel = new Label("Your Score: " + score + " / 5");
        scoreLabel.setStyle("-fx-font-size: 20px;");
        
        String message;
        if (score == 5) {
            message = "Perfect! You're a math wizard!";
        } else if (score >= 3) {
            message = "Great job! You're doing well!";
        } else {
            message = "Good effort! Keep practicing!";
        }
        
        Label messageLabel = new Label(message);
        messageLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #2196F3;");
        
        Button finishButton = new Button("Back to Chat");
        finishButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        finishButton.setOnAction(e -> {
            stage.close();
            onGameEnd.run();
        });
        
        resultRoot.getChildren().addAll(resultLabel, scoreLabel, messageLabel, finishButton);
        
        Scene resultScene = new Scene(resultRoot, 400, 300);
        stage.setScene(resultScene);
    }
}
