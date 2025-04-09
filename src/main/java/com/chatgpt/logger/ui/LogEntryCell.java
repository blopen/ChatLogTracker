package com.chatgpt.logger.ui;

import com.chatgpt.logger.model.ChatEntry;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.time.format.DateTimeFormatter;

/**
 * Custom ListCell to display ChatEntry objects in the ListView.
 */
public class LogEntryCell extends ListCell<ChatEntry> {
    private VBox content;
    private Label timestampLabel;
    private Label previewLabel;
    
    public LogEntryCell() {
        super();
        
        timestampLabel = new Label();
        timestampLabel.setFont(Font.font("System", 10));
        
        previewLabel = new Label();
        previewLabel.setWrapText(true);
        
        content = new VBox(2);
        content.setPadding(new Insets(5));
        content.getChildren().addAll(timestampLabel, previewLabel);
    }
    
    @Override
    protected void updateItem(ChatEntry item, boolean empty) {
        super.updateItem(item, empty);
        
        if (empty || item == null) {
            setGraphic(null);
            setText(null);
        } else {
            // Format and set the timestamp
            String timestamp = item.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            timestampLabel.setText(timestamp);
            
            // Create a preview of the input (first 50 chars)
            String inputPreview = item.getInput().length() > 50 
                    ? item.getInput().substring(0, 50) + "..." 
                    : item.getInput();
            previewLabel.setText(inputPreview);
            
            setGraphic(content);
        }
    }
}
