/**
 * Exercise 36: HTTP Client API (Java 11+)
 * Objective: Make HTTP requests from Java.
 * 
 * Uses HttpClient to fetch data from a public API and parse responses.
 */
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.time.Duration;

public class HTTPClientAPI {
    
    public static void main(String[] args) {
        System.out.println("=== HTTP Client API Example (Java 11+) ===\n");
        
        // Example 1: Simple GET request to GitHub API
        System.out.println("--- Example 1: GitHub User API ---");
        fetchGitHubUser("octocat");
        
        // Example 2: JSONPlaceholder API
        System.out.println("\n--- Example 2: JSONPlaceholder Posts API ---");
        fetchJsonPlaceholderPost(1);
        
        // Example 3: OpenWeather API (requires API key)
        System.out.println("\n--- Example 3: Public Holidays API ---");
        fetchPublicHolidays();
    }
    
    private static void fetchGitHubUser(String username) {
        try {
            // Create HttpClient
            HttpClient client = HttpClient.newHttpClient();
            
            // Create HttpRequest
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/users/" + username))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
            
            System.out.println("Request: " + request.uri());
            
            // Send request and get response
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            // Display response
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Response Body:");
            System.out.println(response.body());
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void fetchJsonPlaceholderPost(int postId) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/posts/" + postId))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
            
            System.out.println("Request: " + request.uri());
            
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status Code: " + response.statusCode());
            
            // Parse JSON response (simple approach)
            String body = response.body();
            System.out.println("Response Preview: " + body.substring(0, 
                Math.min(200, body.length())) + "...");
            
            // Extract title using simple string parsing
            int titleStart = body.indexOf("\"title\"") + 10;
            int titleEnd = body.indexOf("\"", titleStart);
            if (titleStart > 9 && titleEnd > titleStart) {
                String title = body.substring(titleStart, titleEnd);
                System.out.println("Post Title: " + title);
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void fetchPublicHolidays() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            
            // Nager.Date - free public holidays API
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://date.nager.at/api/v3/publicholidays/2024/US"))
                .timeout(Duration.ofSeconds(10))
                .header("User-Agent", "JavaHTTPClient/1.0")
                .GET()
                .build();
            
            System.out.println("Request: " + request.uri());
            
            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status Code: " + response.statusCode());
            
            if (response.statusCode() == 200) {
                String body = response.body();
                System.out.println("Number of characters: " + body.length());
                System.out.println("Response Preview (first 300 chars):");
                System.out.println(body.substring(0, Math.min(300, body.length())) + "...");
                
                // Count holidays
                int count = countOccurrences(body, "\"date\"");
                System.out.println("Number of holidays: " + count);
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static int countOccurrences(String text, String pattern) {
        int count = 0;
        int fromIndex = 0;
        while ((fromIndex = text.indexOf(pattern, fromIndex)) != -1) {
            count++;
            fromIndex += pattern.length();
        }
        return count;
    }
}
