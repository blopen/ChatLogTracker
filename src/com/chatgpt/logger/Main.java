package com.chatgpt.logger;

import com.chatgpt.logger.service.LogService;
import com.chatgpt.logger.ui.MainUI;

import javax.swing.*;
import java.awt.*;

/**
 * Main entry point for the ChatGPT Logger application.
 * Sets up the UI and services.
 */
public class Main {
    /**
     * Application entry point.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Set up system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Failed to set system look and feel: " + e.getMessage());
        }
        
        // Initialize services and UI on the EDT
        SwingUtilities.invokeLater(() -> {
            try {
                // Create services
                LogService logService = new LogService();
                
                // Create and show the main UI
                MainUI mainUI = new MainUI(logService);
                mainUI.setVisible(true);
                
                System.out.println("ChatGPT Logger application started successfully");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Error starting application: " + e.getMessage(),
                        "Startup Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}