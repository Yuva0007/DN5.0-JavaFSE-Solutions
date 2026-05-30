/**
 * Exercise 35: TCP Client-Server Chat
 * Objective: Use Java sockets for TCP communication.
 * 
 * A simple chat system with Server and Client classes.
 * 
 * To run:
 * Terminal 1: java Server
 * Terminal 2: java Client
 */

import java.io.*;
import java.net.*;

// Server class
public class Server {
    private static final int PORT = 5000;
    
    public static void main(String[] args) {
        System.out.println("=== TCP Chat Server ===");
        System.out.println("Server starting on port " + PORT + "...\n");
        
        try {
            // Create ServerSocket
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("✓ Server listening on port " + PORT);
            System.out.println("Waiting for client connection...\n");
            
            // Accept client connection
            Socket clientSocket = serverSocket.accept();
            System.out.println("✓ Client connected!" );
            InetAddress clientAddress = clientSocket.getInetAddress();
            System.out.println("Client Address: " + clientAddress.getHostAddress());
            System.out.println("Client Port: " + clientSocket.getPort());
            System.out.println("\n--- Starting Chat (type 'exit' to quit) ---\n");
            
            // Get input and output streams
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));
            
            String clientMessage, serverMessage;
            
            while (true) {
                // Read message from client
                clientMessage = reader.readLine();
                if (clientMessage == null || clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("\n✗ Client disconnected");
                    break;
                }
                System.out.println("Client: " + clientMessage);
                
                // Send response
                System.out.print("You: ");
                serverMessage = consoleInput.readLine();
                if (serverMessage.equalsIgnoreCase("exit")) {
                    writer.println(serverMessage);
                    System.out.println("Closing connection...");
                    break;
                }
                writer.println(serverMessage);
            }
            
            // Close resources
            reader.close();
            writer.close();
            clientSocket.close();
            serverSocket.close();
            System.out.println("✓ Server closed");
            
        } catch (IOException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
}
