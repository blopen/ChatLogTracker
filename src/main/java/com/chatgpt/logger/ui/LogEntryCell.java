package com.chatgpt.logger.ui;

import com.chatgpt.logger.model.ChatEntry;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;

/**
 * Component for displaying a single chat entry in a list or panel.
 * Displays both input and output with proper formatting.
 */
public class LogEntryCell extends JPanel {
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final Color INPUT_COLOR = new Color(230, 240, 250);
    private static final Color OUTPUT_COLOR = new Color(240, 250, 240);
    private static final Color TIMESTAMP_COLOR = new Color(180, 180, 180);
    
    private final ChatEntry entry;

    /**
     * Creates a new log entry cell for the given chat entry.
     * 
     * @param entry The chat entry to display
     */
    public LogEntryCell(ChatEntry entry) {
        this.entry = entry;
        setLayout(new BorderLayout(0, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setBackground(Color.WHITE);
        
        // Create the timestamp label
        JLabel timestampLabel = new JLabel(entry.getTimestamp().format(TIMESTAMP_FORMAT));
        timestampLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        timestampLabel.setForeground(TIMESTAMP_COLOR);
        
        // Create the input panel
        JPanel inputPanel = createTextPanel(entry.getInput(), "User Input", INPUT_COLOR);
        
        // Create the output panel
        JPanel outputPanel = createTextPanel(entry.getOutput(), "ChatGPT Response", OUTPUT_COLOR);
        
        // Add components to panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.add(timestampLabel);
        
        JPanel contentPanel = new JPanel(new BorderLayout(0, 10));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(inputPanel, BorderLayout.NORTH);
        contentPanel.add(outputPanel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a text panel with a title and content.
     * 
     * @param text The text content
     * @param title The title for the panel
     * @param color The background color
     * @return The created panel
     */
    private JPanel createTextPanel(String text, String title, Color color) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        JTextArea textArea = new JTextArea(text);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(color);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(0, Math.min(100, Math.max(50, text.length() / 5))));
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    /**
     * Returns the chat entry displayed by this cell.
     * 
     * @return The chat entry
     */
    public ChatEntry getEntry() {
        return entry;
    }
}