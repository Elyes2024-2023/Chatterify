package chatterify.data;

import java.io.*;
import java.util.*;

/**
 * DataManager handles saving and loading user scores and game statistics.
 */
public class DataManager {
    
    private static final String SCORES_FILE = "chatterify_scores.txt";
    private static final String SEPARATOR = ":";
    
    private Map<String, List<Integer>> scores = new HashMap<>();
    
    public DataManager() {
        loadScores();
    }
    
    /**
     * Save a score for a specific game.
     */
    public void saveScore(String gameName, int score) {
        if (!scores.containsKey(gameName)) {
            scores.put(gameName, new ArrayList<>());
        }
        scores.get(gameName).add(score);
        saveToFile();
    }
    
    /**
     * Get all scores for a specific game.
     */
    public List<Integer> getScores(String gameName) {
        return scores.getOrDefault(gameName, new ArrayList<>());
    }
    
    /**
     * Get total games played across all games.
     */
    public int getTotalGames() {
        return scores.values().stream()
                     .mapToInt(List::size)
                     .sum();
    }
    
    /**
     * Get the average score for a specific game.
     */
    public double getAverageScore(String gameName) {
        List<Integer> gameScores = getScores(gameName);
        if (gameScores.isEmpty()) {
            return 0.0;
        }
        return gameScores.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
    
    /**
     * Get the highest score for a specific game.
     */
    public int getHighScore(String gameName) {
        List<Integer> gameScores = getScores(gameName);
        if (gameScores.isEmpty()) {
            return 0;
        }
        return gameScores.stream().mapToInt(Integer::intValue).max().orElse(0);
    }
    
    /**
     * Load scores from file.
     */
    private void loadScores() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SCORES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(SEPARATOR)) {
                    String[] parts = line.split(SEPARATOR);
                    if (parts.length >= 2) {
                        String gameName = parts[0];
                        try {
                            int score = Integer.parseInt(parts[1]);
                            if (!scores.containsKey(gameName)) {
                                scores.put(gameName, new ArrayList<>());
                            }
                            scores.get(gameName).add(score);
                        } catch (NumberFormatException e) {
                            // Skip invalid lines
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet, that's okay
        } catch (IOException e) {
            System.err.println("Error loading scores: " + e.getMessage());
        }
    }
    
    /**
     * Save scores to file.
     */
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SCORES_FILE))) {
            for (Map.Entry<String, List<Integer>> entry : scores.entrySet()) {
                String gameName = entry.getKey();
                for (Integer score : entry.getValue()) {
                    writer.println(gameName + SEPARATOR + score);
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving scores: " + e.getMessage());
        }
    }
}
