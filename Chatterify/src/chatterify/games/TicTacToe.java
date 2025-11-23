package chatterify.games;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Tic Tac Toe game implementation.
 * Players alternate turns with X and O.
 */
public class TicTacToe {
    
    private Button[][] buttons = new Button[3][3];
    private boolean xTurn = true;
    private Label statusLabel;
    private Runnable onGameEnd;
    private boolean gameFinished = false;
    
    public void start(Stage primaryStage, Runnable onEndCallback) {
        this.onGameEnd = onEndCallback;
        primaryStage.setTitle("Tic Tac Toe - Chatterify");
        
        VBox root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");
        
        // Title
        Label titleLabel = new Label("Tic Tac Toe");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Status label
        statusLabel = new Label("Player X's turn");
        statusLabel.setStyle("-fx-font-size: 16px;");
        
        // Game board
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                final int finalRow = row;
                final int finalCol = col;
                Button button = new Button();
                button.setPrefSize(80, 80);
                button.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
                button.setOnAction(e -> handleButtonClick(button, finalRow, finalCol));
                buttons[row][col] = button;
                grid.add(button, col, row);
            }
        }
        
        // Back button
        Button backButton = new Button("Back to Chat");
        backButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setOnAction(e -> {
            primaryStage.close();
            onGameEnd.run();
        });
        
        root.getChildren().addAll(titleLabel, statusLabel, grid, backButton);
        
        Scene scene = new Scene(root, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    private void handleButtonClick(Button button, int row, int col) {
        if (!button.getText().isEmpty() || gameFinished) {
            return;
        }
        
        // Set the button text
        if (xTurn) {
            button.setText("X");
            button.setStyle("-fx-background-color: #FFC107; -fx-font-size: 24px; -fx-font-weight: bold;");
            statusLabel.setText("Player O's turn");
        } else {
            button.setText("O");
            button.setStyle("-fx-background-color: #4CAF50; -fx-font-size: 24px; -fx-font-weight: bold;");
            statusLabel.setText("Player X's turn");
        }
        
        xTurn = !xTurn;
        
        // Check for win or draw
        String winner = checkWinner();
        if (winner != null) {
            gameFinished = true;
            if (winner.equals("X")) {
                statusLabel.setText("Player X wins!");
                statusLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: green; -fx-font-weight: bold;");
            } else if (winner.equals("O")) {
                statusLabel.setText("Player O wins!");
                statusLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: green; -fx-font-weight: bold;");
            } else {
                statusLabel.setText("It's a draw!");
                statusLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: orange; -fx-font-weight: bold;");
            }
        }
    }
    
    private String checkWinner() {
        // Check rows
        for (int row = 0; row < 3; row++) {
            if (!buttons[row][0].getText().isEmpty() &&
                buttons[row][0].getText().equals(buttons[row][1].getText()) &&
                buttons[row][1].getText().equals(buttons[row][2].getText())) {
                return buttons[row][0].getText();
            }
        }
        
        // Check columns
        for (int col = 0; col < 3; col++) {
            if (!buttons[0][col].getText().isEmpty() &&
                buttons[0][col].getText().equals(buttons[1][col].getText()) &&
                buttons[1][col].getText().equals(buttons[2][col].getText())) {
                return buttons[0][col].getText();
            }
        }
        
        // Check diagonals
        if (!buttons[0][0].getText().isEmpty() &&
            buttons[0][0].getText().equals(buttons[1][1].getText()) &&
            buttons[1][1].getText().equals(buttons[2][2].getText())) {
            return buttons[0][0].getText();
        }
        
        if (!buttons[0][2].getText().isEmpty() &&
            buttons[0][2].getText().equals(buttons[1][1].getText()) &&
            buttons[1][1].getText().equals(buttons[2][0].getText())) {
            return buttons[0][2].getText();
        }
        
        // Check for draw
        boolean isDraw = true;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (buttons[row][col].getText().isEmpty()) {
                    isDraw = false;
                    break;
                }
            }
            if (!isDraw) break;
        }
        
        return isDraw ? "Draw" : null;
    }
}
