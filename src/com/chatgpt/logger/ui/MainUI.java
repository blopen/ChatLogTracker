package com.chatgpt.logger.ui;

import com.chatgpt.logger.model.ChatEntry;
import com.chatgpt.logger.model.ChatLog;
import com.chatgpt.logger.service.LogService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Main UI for the Chat Logger application.
 * Provides a user interface for viewing, creating, and managing chat logs.
 */
public class MainUI extends JFrame {
    private static final String TITLE = "ChatGPT Logger";
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    private final LogService logService;
    
    // UI components
    private JComboBox<ChatLog> logSelector;
    private JPanel logPanel;
    private JTextField inputField;
    private JTextArea outputField;
    private JButton submitButton;
    private JLabel statusLabel;
    
    /**
     * Creates and initializes the main UI.
     * 
     * @param logService The log service to use
     */
    public MainUI(LogService logService) {
        this.logService = logService;
        
        // Set up the frame
        setTitle(TITLE);
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create UI components
        createUIComponents();
        
        // Load data
        refreshLogSelector();
        refreshLogDisplay();
        
        // Add window listener for cleanup
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Any cleanup needed before exit
            }
        });
    }
    
    /**
     * Creates and arranges all UI components.
     */
    private void createUIComponents() {
        // Main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Top panel for log selection and actions
        JPanel topPanel = new JPanel(new BorderLayout(5, 0));
        
        // Log selector
        logSelector = new JComboBox<>();
        logSelector.setRenderer(new LogCellRenderer());
        logSelector.addActionListener(e -> handleLogSelection());
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton newLogButton = new JButton("New Log");
        newLogButton.addActionListener(e -> createNewLog());
        
        JButton deleteLogButton = new JButton("Delete Log");
        deleteLogButton.addActionListener(e -> deleteCurrentLog());
        
        JButton exportButton = new JButton("Export");
        exportButton.addActionListener(e -> exportCurrentLog());
        
        JButton importButton = new JButton("Import");
        importButton.addActionListener(e -> importLog());
        
        buttonPanel.add(newLogButton);
        buttonPanel.add(deleteLogButton);
        buttonPanel.add(exportButton);
        buttonPanel.add(importButton);
        
        topPanel.add(new JLabel("Select Log:"), BorderLayout.WEST);
        topPanel.add(logSelector, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // Center panel for log display
        logPanel = new JPanel();
        logPanel.setLayout(new BoxLayout(logPanel, BoxLayout.Y_AXIS));
        JScrollPane logScrollPane = new JScrollPane(logPanel);
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // Bottom panel for input
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        
        // Input field
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.setBorder(new EmptyBorder(5, 0, 5, 0));
        inputPanel.add(new JLabel("User Input:"), BorderLayout.NORTH);
        
        inputField = new JTextField();
        inputPanel.add(inputField, BorderLayout.CENTER);
        
        // Output field
        JPanel outputPanel = new JPanel(new BorderLayout(5, 5));
        outputPanel.setBorder(new EmptyBorder(5, 0, 5, 0));
        outputPanel.add(new JLabel("ChatGPT Response:"), BorderLayout.NORTH);
        
        outputField = new JTextArea(5, 40);
        outputField.setLineWrap(true);
        outputField.setWrapStyleWord(true);
        JScrollPane outputScrollPane = new JScrollPane(outputField);
        outputPanel.add(outputScrollPane, BorderLayout.CENTER);
        
        // Submit button
        submitButton = new JButton("Add Entry");
        submitButton.addActionListener(e -> addNewEntry());
        
        JPanel buttonPanelBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanelBottom.add(submitButton);
        
        // Status label
        statusLabel = new JLabel("Ready");
        statusLabel.setBorder(new EmptyBorder(5, 0, 0, 0));
        
        // Add all to bottom panel
        bottomPanel.add(inputPanel, BorderLayout.NORTH);
        bottomPanel.add(outputPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanelBottom, BorderLayout.EAST);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);
        
        // Add panels to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(logScrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        setContentPane(mainPanel);
    }
    
    /**
     * Refreshes the log selector with current logs.
     */
    private void refreshLogSelector() {
        logSelector.removeAllItems();
        for (ChatLog log : logService.getAllLogs()) {
            logSelector.addItem(log);
        }
        
        // Select the active log
        ChatLog activeLog = logService.getActiveLog();
        if (activeLog != null) {
            logSelector.setSelectedItem(activeLog);
        }
    }
    
    /**
     * Refreshes the log display with entries from the current log.
     */
    private void refreshLogDisplay() {
        logPanel.removeAll();
        
        ChatLog currentLog = logService.getActiveLog();
        if (currentLog != null) {
            List<ChatEntry> entries = currentLog.getEntries();
            if (entries.isEmpty()) {
                JLabel emptyLabel = new JLabel("No entries in this log. Add one below.");
                emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                emptyLabel.setBorder(new EmptyBorder(20, 0, 0, 0));
                logPanel.add(emptyLabel);
            } else {
                for (ChatEntry entry : entries) {
                    LogEntryCell cell = new LogEntryCell(entry);
                    cell.setMaximumSize(new Dimension(Integer.MAX_VALUE, cell.getPreferredSize().height));
                    logPanel.add(cell);
                    logPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                }
            }
        } else {
            JLabel noLogLabel = new JLabel("No log selected. Create one using 'New Log'.");
            noLogLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            logPanel.add(noLogLabel);
        }
        
        logPanel.revalidate();
        logPanel.repaint();
    }
    
    /**
     * Handles log selection from the dropdown.
     */
    private void handleLogSelection() {
        ChatLog selected = (ChatLog) logSelector.getSelectedItem();
        if (selected != null) {
            logService.setActiveLog(selected.getId());
            refreshLogDisplay();
            updateStatus("Selected log: " + selected.getName());
        }
    }
    
    /**
     * Creates a new log after prompting for a name.
     */
    private void createNewLog() {
        String name = JOptionPane.showInputDialog(this, "Enter a name for the new log:", "Create New Log", JOptionPane.QUESTION_MESSAGE);
        if (name != null && !name.trim().isEmpty()) {
            ChatLog newLog = logService.createLog(name);
            refreshLogSelector();
            logSelector.setSelectedItem(newLog);
            refreshLogDisplay();
            updateStatus("Created new log: " + newLog.getName());
        }
    }
    
    /**
     * Deletes the current log after confirmation.
     */
    private void deleteCurrentLog() {
        ChatLog current = (ChatLog) logSelector.getSelectedItem();
        if (current != null) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete the log '" + current.getName() + "'?\nThis action cannot be undone.",
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                logService.deleteLog(current.getId());
                refreshLogSelector();
                refreshLogDisplay();
                updateStatus("Deleted log: " + current.getName());
            }
        }
    }
    
    /**
     * Adds a new entry to the current log.
     */
    private void addNewEntry() {
        String input = inputField.getText().trim();
        String output = outputField.getText().trim();
        
        if (input.isEmpty() || output.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both input and output are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            ChatEntry entry = new ChatEntry(input, output);
            logService.addEntry(entry, null); // Use active log
            
            // Clear fields
            inputField.setText("");
            outputField.setText("");
            
            // Refresh display
            refreshLogDisplay();
            updateStatus("Added new entry");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding entry: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Exports the current log to a file.
     */
    private void exportCurrentLog() {
        ChatLog current = (ChatLog) logSelector.getSelectedItem();
        if (current == null) {
            JOptionPane.showMessageDialog(this, "No log selected to export.", "Export Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Log");
        fileChooser.setSelectedFile(new File(current.getName().replaceAll("[^a-zA-Z0-9.-]", "_") + ".log"));
        fileChooser.setFileFilter(new FileNameExtensionFilter("Log Files (*.log)", "log"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                logService.exportLog(current, selectedFile.getAbsolutePath());
                updateStatus("Exported log to: " + selectedFile.getName());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error exporting log: " + e.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Imports a log from a file.
     */
    private void importLog() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Import Log");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Log Files (*.log)", "log"));
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                ChatLog imported = logService.importLog(selectedFile.getAbsolutePath());
                refreshLogSelector();
                logSelector.setSelectedItem(imported);
                refreshLogDisplay();
                updateStatus("Imported log: " + imported.getName());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error importing log: " + e.getMessage(), "Import Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Updates the status label with a message.
     * 
     * @param message The status message
     */
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
    
    /**
     * Custom renderer for the log selector.
     */
    private static class LogCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            if (value instanceof ChatLog) {
                ChatLog log = (ChatLog) value;
                setText(log.getName() + " (" + log.getEntryCount() + " entries)");
            }
            
            return this;
        }
    }
}