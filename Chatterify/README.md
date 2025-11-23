# Chatterify - Your Friendly Chatbot with Mini-Games

Chatterify is a JavaFX-based chatbot application that offers three entertaining mini-games:
1. **Tic Tac Toe** - Classic X/O game
2. **Quick Math** - Arithmetic challenge
3. **Guess the Word** - Word guessing game

## Features

- 🎮 **Three Mini-Games**: Play Tic Tac Toe, Quick Math, or Guess the Word
- 📊 **Score Tracking**: Your scores are automatically saved to a local file
- 💬 **Interactive Chat**: Chat with the friendly Chatterify bot
- 🌐 **Network Integration**: Fetches motivational quotes from an online API
- 💾 **Data Persistence**: Scores are saved and can be loaded on subsequent sessions

## Project Structure

```
Chatterify/
├── src/
│   └── chatterify/
│       ├── Main.java              # Main entry point
│       ├── ChatBot.java           # Chatbot logic
│       ├── games/
│       │   ├── TicTacToe.java     # Tic Tac Toe game
│       │   ├── QuickMath.java     # Quick Math game
│       │   └── GuessWord.java     # Guess the Word game
│       ├── data/
│       │   └── DataManager.java   # Score management
│       └── network/
│           └── QuoteFetcher.java  # Quote fetching from API
└── pom.xml                         # Maven build configuration
```

## Requirements

- Java 11 or higher
- Maven 3.6 or higher
- JavaFX 11 or higher

## Building the Project

### Using Maven:

```bash
cd Chatterify
mvn clean compile
mvn javafx:run
```

### Using IDE:

1. Import the project as a Maven project
2. Configure Java SDK 11 or higher
3. Run the `Main.java` class

## How to Play

1. **Start the Application**: Run the Main class
2. **Choose a Game**: Type the game number (1, 2, or 3) or the game name
3. **Play the Game**: 
   - **Tic Tac Toe**: Click on the grid to place X or O
   - **Quick Math**: Answer arithmetic questions
   - **Guess the Word**: Guess letters to complete the word
4. **Return to Chat**: Click "Back to Chat" after playing

## Game Descriptions

### Tic Tac Toe
A classic 3x3 grid game where players alternate placing X and O. First to get three in a row wins!

### Quick Math
Test your arithmetic skills with 5 random addition or subtraction questions. Score is displayed at the end.

### Guess the Word
Guess the hidden word letter by letter. You have 7 incorrect guesses before the game ends.

## Data Management

Scores are automatically saved to `chatterify_scores.txt` in the project directory. The DataManager class handles:
- Saving scores per game
- Loading previous scores
- Calculating statistics (total games, average scores, high scores)

## Network Features

The application fetches motivational quotes from the Quotable API (https://api.quotable.io/random). If the API is unavailable, fallback quotes are displayed.

## Technologies Used

- **JavaFX**: GUI framework
- **Maven**: Build automation
- **Java 11**: Programming language

## Author

Created as a comprehensive Java project demonstrating:
- GUI development with JavaFX
- Object-oriented programming
- File I/O operations
- Network API integration
- Multi-module project structure

## License

This project is created for educational purposes.
