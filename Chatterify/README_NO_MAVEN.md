# Chatterify - Running Without Maven

This guide explains how to run Chatterify using only Java, without Maven.

## Prerequisites

1. **Java 11 or higher** (You have Java 17 installed ✓)
2. **JavaFX SDK** (Required for GUI)

## Quick Start

### Option 1: Try Simple Run (May Not Work)
```bash
run_simple.bat
```

This will attempt to compile and run with your current JDK. However, most standard JDKs don't include JavaFX, so you'll likely need Option 2.

### Option 2: With JavaFX SDK (Recommended)

1. **Download JavaFX SDK**
   - Go to: https://gluonhq.com/products/javafx/
   - Download JavaFX SDK for Windows (version 17 or 11)
   - Extract to a folder (e.g., `C:\javafx-sdk-17`)

2. **Update the Script**
   - Open `compile_and_run.bat` in a text editor
   - Find the line: `set JAVAFX_PATH=C:\javafx-sdk-17\lib`
   - Update it to match your JavaFX location

3. **Run the Application**
   ```bash
   compile_and_run.bat
   ```

## What Changed from Maven Version?

- ✅ Removed `pom.xml` and Maven dependencies
- ✅ Fixed compilation errors in game files
- ✅ Created batch scripts for compilation and execution
- ✅ All Java source code remains the same
- ✅ Project structure unchanged (src/chatterify/...)

## Project Structure

```
Chatterify/
├── src/
│   └── chatterify/
│       ├── Main.java              # Entry point
│       ├── ChatBot.java           # Chatbot logic
│       ├── games/
│       │   ├── TicTacToe.java
│       │   ├── QuickMath.java
│       │   └── GuessWord.java
│       ├── data/
│       │   └── DataManager.java
│       └── network/
│           └── QuoteFetcher.java
├── out/                            # Compiled classes (created automatically)
├── compile_and_run.bat            # Main run script (with JavaFX)
├── run_simple.bat                 # Simple run script (may not work)
└── README_NO_MAVEN.md             # This file
```

## Manual Compilation (Advanced)

If you prefer to compile manually:

```bash
# Create output directory
mkdir out

# Compile (with JavaFX)
javac --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.graphics -d out -sourcepath src src\chatterify\*.java src\chatterify\data\*.java src\chatterify\network\*.java src\chatterify\games\*.java

# Run (with JavaFX)
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.graphics -cp out chatterify.Main
```

## Troubleshooting

### "javafx.application.Application not found"
- You need to download JavaFX SDK and use `compile_and_run.bat`

### "Java is not installed"
- Install Java 11 or higher from: https://adoptium.net/

### "Module not found" errors
- Make sure your JAVAFX_PATH in the batch file points to the `lib` folder inside your JavaFX SDK

## Alternative: Use an IDE

You can also import this project into an IDE:

1. **IntelliJ IDEA**
   - File → Open → Select the Chatterify folder
   - Configure JavaFX library in Project Structure
   - Run Main.java

2. **Eclipse**
   - File → Import → Existing Projects into Workspace
   - Add JavaFX to build path
   - Run Main.java

3. **VS Code**
   - Install Java Extension Pack
   - Configure JavaFX in settings
   - Run Main.java

## Features

- 🎮 Three Mini-Games: Tic Tac Toe, Quick Math, Guess the Word
- 💬 Interactive Chatbot
- 📊 Score Tracking (saved to chatterify_scores.txt)
- 🌐 Motivational Quotes from API
