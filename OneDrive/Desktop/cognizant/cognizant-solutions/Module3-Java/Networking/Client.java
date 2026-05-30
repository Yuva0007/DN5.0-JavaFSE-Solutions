/**
 * Exercise 35: TCP Client-Server Chat (Client)
 * Objective: Use Java sockets for TCP communication.
 * 
 * Client class for the TCP chat system.
 * 
 * To run:
 * Terminal 1: java Server
 * Terminal 2: java Client
 */

import java.io.*;
import java.net.*;

public class Client {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;
    
    public static void main(String[] args) {
        System.out.println("=== TCP Chat Client ===");
        System.out.println("Connecting to server at " + SERVER_HOST + ":" + SERVER_PORT + "...\n");
        
        try {
            // Create Socket
            Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
            System.out.println("✓ Connected to server!");
            System.out.println("Server Address: " + socket.getInetAddress().getHostAddress());
            System.out.println("Server Port: " + socket.getPort());
            System.out.println("\n--- Chat Started (type 'exit' to quit) ---\n");
            
            // Get input and output streams
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));
            
            String clientMessage, serverMessage;
            
            while (true) {
                // Send message to server
                System.out.print("You: ");
                clientMessage = consoleInput.readLine();
                writer.println(clientMessage);
                
                if (clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Closing connection...");
                    break;
                }
                
                // Receive response from server
                serverMessage = reader.readLine();
                if (serverMessage == null || serverMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Server: " + serverMessage);
                    System.out.println("\n✗ Server disconnected");
                    break;
                }
                System.out.println("Server: " + serverMessage);
            }
            
            // Close resources
            reader.close();
            writer.close();
            socket.close();
            System.out.println("✓ Client closed");
            
        } catch (ConnectException e) {
            System.out.println("✗ Error: Could not connect to server. Make sure server is running.");
        } catch (IOException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
}
