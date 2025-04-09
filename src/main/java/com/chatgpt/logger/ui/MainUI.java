package com.chatgpt.logger.ui;

import com.chatgpt.logger.model.ChatEntry;
import com.chatgpt.logger.model.ChatLog;
import com.chatgpt.logger.service.LogService;
import com.chatgpt.logger.util.FileUtil;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Main UI class for the ChatGPT Logger application.
 */
public class MainUI extends Application {
    private static final Logger logger = LogManager.getLogger(MainUI.class);
    
    private LogService logService;
    private ListView<ChatEntry> logListView;
    private ObservableList<ChatEntry> logEntries;
    private FilteredList<ChatEntry> filteredLogEntries;
    private TextField searchField;
    private TextArea inputArea;
    private TextArea outputArea;
    private TextArea selectedEntryDetailsArea;
    
    @Override
    public void start(Stage primaryStage) {
        logService = new LogService();
        
        // Initialize the main layout
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        
        // Create menu bar
        MenuBar menuBar = createMenuBar(primaryStage);
        root.setTop(menuBar);
        
        // Create main content
        SplitPane mainSplitPane = new SplitPane();
        
        // Left side - Log entries list and search
        VBox leftPanel = createLeftPanel();
        
        // Right side - Input/Output areas and details of selected entry
        VBox rightPanel = createRightPanel();
        
        mainSplitPane.getItems().addAll(leftPanel, rightPanel);
        mainSplitPane.setDividerPositions(0.3);
        
        root.setCenter(mainSplitPane);
        
        // Create and add the bottom toolbar
        HBox bottomBar = createBottomToolbar();
        root.setBottom(bottomBar);
        
        // Setup the scene and stage
        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setTitle("ChatGPT Logger");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        logger.info("ChatGPT Logger application started successfully");
    }
    
    private MenuBar createMenuBar(Stage primaryStage) {
        MenuBar menuBar = new MenuBar();
        
        // File menu
        Menu fileMenu = new Menu("File");
        
        MenuItem newLogItem = new MenuItem("New Log");
        newLogItem.setOnAction(e -> {
            logService.newLog();
            refreshLogList();
            logger.info("New log created");
        });
        
        MenuItem saveLogItem = new MenuItem("Save Log");
        saveLogItem.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Log");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("JSON Files", "*.json"));
            File file = fileChooser.showSaveDialog(primaryStage);
            
            if (file != null) {
                FileUtil.saveLogToFile(logService.getCurrentLog(), file);
                logger.info("Log saved to file: " + file.getAbsolutePath());
            }
        });
        
        MenuItem loadLogItem = new MenuItem("Load Log");
        loadLogItem.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Load Log");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("JSON Files", "*.json"));
            File file = fileChooser.showOpenDialog(primaryStage);
            
            if (file != null) {
                Optional<ChatLog> loadedLog = FileUtil.loadLogFromFile(file);
                loadedLog.ifPresent(chatLog -> {
                    logService.setCurrentLog(chatLog);
                    refreshLogList();
                    logger.info("Log loaded from file: " + file.getAbsolutePath());
                });
            }
        });
        
        MenuItem exportCsvItem = new MenuItem("Export as CSV");
        exportCsvItem.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Export Log as CSV");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            File file = fileChooser.showSaveDialog(primaryStage);
            
            if (file != null) {
                FileUtil.exportLogAsCsv(logService.getCurrentLog(), file);
                logger.info("Log exported as CSV to: " + file.getAbsolutePath());
            }
        });
        
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> {
            primaryStage.close();
            logger.info("Application closed");
        });
        
        fileMenu.getItems().addAll(newLogItem, saveLogItem, loadLogItem, 
                new SeparatorMenuItem(), exportCsvItem, new SeparatorMenuItem(), exitItem);
        
        // Help menu
        Menu helpMenu = new Menu("Help");
        
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("About ChatGPT Logger");
            alert.setHeaderText("ChatGPT Logger");
            alert.setContentText("A simple application to log and protocol your ChatGPT interactions.");
            alert.showAndWait();
        });
        
        helpMenu.getItems().add(aboutItem);
        
        menuBar.getMenus().addAll(fileMenu, helpMenu);
        return menuBar;
    }
    
    private VBox createLeftPanel() {
        VBox leftPanel = new VBox(10);
        leftPanel.setPadding(new Insets(10));
        
        // Search field
        searchField = new TextField();
        searchField.setPromptText("Search logs...");
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterLogs(newValue);
        });
        
        // Log entries list
        logEntries = FXCollections.observableArrayList(logService.getCurrentLog().getEntries());
        filteredLogEntries = new FilteredList<>(logEntries);
        logListView = new ListView<>(filteredLogEntries);
        logListView.setCellFactory(lv -> new LogEntryCell());
        logListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        displaySelectedEntry(newValue);
                    }
                });
        
        VBox.setVgrow(logListView, Priority.ALWAYS);
        
        leftPanel.getChildren().addAll(new Label("Search:"), searchField, new Label("Log Entries:"), logListView);
        return leftPanel;
    }
    
    private VBox createRightPanel() {
        VBox rightPanel = new VBox(10);
        rightPanel.setPadding(new Insets(10));
        
        // Split pane for input/output and details
        SplitPane rightSplitPane = new SplitPane();
        rightSplitPane.setOrientation(javafx.geometry.Orientation.VERTICAL);
        
        // Input/Output areas
        VBox inputOutputBox = new VBox(10);
        inputOutputBox.setPadding(new Insets(5));
        
        Label inputLabel = new Label("Input:");
        inputArea = new TextArea();
        inputArea.setPromptText("Enter your message to ChatGPT here...");
        inputArea.setPrefRowCount(5);
        VBox.setVgrow(inputArea, Priority.ALWAYS);
        
        Label outputLabel = new Label("Output:");
        outputArea = new TextArea();
        outputArea.setPromptText("ChatGPT response will appear here...");
        outputArea.setPrefRowCount(8);
        outputArea.setEditable(false);
        VBox.setVgrow(outputArea, Priority.ALWAYS);
        
        Button logButton = new Button("Log Interaction");
        logButton.setOnAction(e -> logCurrentInteraction());
        
        inputOutputBox.getChildren().addAll(inputLabel, inputArea, outputLabel, outputArea, logButton);
        
        // Selected entry details
        VBox detailsBox = new VBox(5);
        detailsBox.setPadding(new Insets(5));
        
        Label detailsLabel = new Label("Selected Entry Details:");
        selectedEntryDetailsArea = new TextArea();
        selectedEntryDetailsArea.setEditable(false);
        VBox.setVgrow(selectedEntryDetailsArea, Priority.ALWAYS);
        
        detailsBox.getChildren().addAll(detailsLabel, selectedEntryDetailsArea);
        
        rightSplitPane.getItems().addAll(inputOutputBox, detailsBox);
        rightSplitPane.setDividerPositions(0.6);
        
        VBox.setVgrow(rightSplitPane, Priority.ALWAYS);
        rightPanel.getChildren().add(rightSplitPane);
        
        return rightPanel;
    }
    
    private HBox createBottomToolbar() {
        HBox bottomBar = new HBox(10);
        bottomBar.setPadding(new Insets(10, 10, 10, 10));
        
        Label statusLabel = new Label("Ready");
        
        Separator separator = new Separator();
        HBox.setHgrow(separator, Priority.ALWAYS);
        
        Label entryCountLabel = new Label("Entries: " + logEntries.size());
        
        // Update entry count label when log entries change
        logEntries.addListener((javafx.collections.ListChangeListener.Change<? extends ChatEntry> c) -> {
            entryCountLabel.setText("Entries: " + logEntries.size());
        });
        
        bottomBar.getChildren().addAll(statusLabel, separator, entryCountLabel);
        return bottomBar;
    }
    
    private void filterLogs(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            filteredLogEntries.setPredicate(entry -> true);
        } else {
            String lowerCaseFilter = searchText.toLowerCase();
            filteredLogEntries.setPredicate(entry -> 
                    entry.getInput().toLowerCase().contains(lowerCaseFilter) ||
                    entry.getOutput().toLowerCase().contains(lowerCaseFilter) ||
                    entry.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                            .contains(lowerCaseFilter)
            );
        }
    }
    
    private void logCurrentInteraction() {
        String input = inputArea.getText().trim();
        String output = outputArea.getText().trim();
        
        if (input.isEmpty()) {
            showAlert("Input Required", "Please enter input text before logging.");
            return;
        }
        
        if (output.isEmpty()) {
            showAlert("Output Required", "Please enter output text before logging.");
            return;
        }
        
        ChatEntry newEntry = new ChatEntry(input, output, LocalDateTime.now());
        logService.addEntry(newEntry);
        refreshLogList();
        
        // Clear the input and output areas
        inputArea.clear();
        outputArea.clear();
        
        logger.info("New chat interaction logged");
    }
    
    private void displaySelectedEntry(ChatEntry entry) {
        if (entry == null) {
            selectedEntryDetailsArea.clear();
            return;
        }
        
        StringBuilder detailsBuilder = new StringBuilder();
        detailsBuilder.append("Timestamp: ")
                .append(entry.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .append("\n\n");
        
        detailsBuilder.append("Input:\n")
                .append(entry.getInput())
                .append("\n\n");
        
        detailsBuilder.append("Output:\n")
                .append(entry.getOutput());
        
        selectedEntryDetailsArea.setText(detailsBuilder.toString());
        
        // Also set the input and output text areas
        inputArea.setText(entry.getInput());
        outputArea.setText(entry.getOutput());
    }
    
    private void refreshLogList() {
        logEntries.setAll(logService.getCurrentLog().getEntries());
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
