package com.mateo.basiliskServer;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ServerController {
	
	private static final int PORT = 8888;
    private static Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();
	
	@FXML 
	private Label confirmation;
	
	public void lancerServer() {
		
		try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                
                Socket clientSocket = serverSocket.accept();
                confirmation.setText("✅ Nouveau client connecté: " + clientSocket.getInetAddress());
                
                InputStream input = clientSocket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));
                String message = reader.readLine();
                
                OutputStream out = clientSocket.getOutputStream();
            }
        } catch (IOException e) {
            confirmation.setText("❌ Erreur serveur: " + e.getMessage());
        }
	}
}
