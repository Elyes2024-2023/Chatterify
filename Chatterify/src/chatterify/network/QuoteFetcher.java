package chatterify.network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * QuoteFetcher fetches inspirational quotes from the quotable.io API.
 */
public class QuoteFetcher {
    
    private static final String API_URL = "https://api.quotable.io/random";
    
    /**
     * Fetch a random quote from the API.
     * Returns null if fetching fails.
     */
    public String fetchQuote() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            
            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
                );
                
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                
                // Parse JSON response (simple parsing)
                String quote = parseQuote(response.toString());
                return quote;
            }
        } catch (Exception e) {
            System.err.println("Error fetching quote: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Parse the quote from JSON response.
     * Simple JSON parsing without external libraries.
     */
    private String parseQuote(String json) {
        try {
            // Find the content field
            int contentStart = json.indexOf("\"content\":\"") + 11;
            int contentEnd = json.indexOf("\"", contentStart);
            String quote = json.substring(contentStart, contentEnd);
            
            // Find the author field
            int authorStart = json.indexOf("\"author\":\"") + 10;
            int authorEnd = json.indexOf("\"", authorStart);
            String author = json.substring(authorStart, authorEnd);
            
            return "\"" + quote + "\" - " + author;
        } catch (Exception e) {
            return "Stay motivated and keep learning!";
        }
    }
    
    /**
     * Get a fallback motivational quote if API fails.
     */
    public String getFallbackQuote() {
        String[] quotes = {
            "\"The only way to do great work is to love what you do.\" - Steve Jobs",
            "\"Success is not final, failure is not fatal: it is the courage to continue that counts.\" - Winston Churchill",
            "\"The future belongs to those who believe in the beauty of their dreams.\" - Eleanor Roosevelt",
            "\"It does not matter how slowly you go as long as you do not stop.\" - Confucius",
            "\"The only impossible journey is the one you never begin.\" - Tony Robbins"
        };
        
        return quotes[(int) (Math.random() * quotes.length)];
    }
}
