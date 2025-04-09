package com.chatgpt.logger.service;

import com.chatgpt.logger.model.ChatEntry;
import com.chatgpt.logger.model.ChatLog;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class to manage chat logs.
 */
public class LogService {
    private static final Logger logger = LogManager.getLogger(LogService.class);
    
    private ChatLog currentLog;
    private List<ChatLog> logHistory;
    
    /**
     * Creates a new LogService with an initial empty log.
     */
    public LogService() {
        logHistory = new ArrayList<>();
        newLog();
    }
    
    /**
     * Creates a new log and sets it as the current log.
     * 
     * @return The newly created log
     */
    public ChatLog newLog() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        currentLog = new ChatLog("ChatGPT Log " + timestamp);
        logHistory.add(currentLog);
        logger.info("Created new log: {}", currentLog.getName());
        return currentLog;
    }
    
    /**
     * Adds a new entry to the current log.
     * 
     * @param entry The chat entry to add
     */
    public void addEntry(ChatEntry entry) {
        if (entry == null) {
            logger.warn("Attempted to add null entry to log");
            return;
        }
        
        currentLog.addEntry(entry);
        logger.info("Added new entry to log: {}", entry);
    }
    
    /**
     * Adds a new entry to the current log with the given input and output.
     * 
     * @param input The user's input to ChatGPT
     * @param output The response from ChatGPT
     * @return The created and added entry
     */
    public ChatEntry addEntry(String input, String output) {
        ChatEntry entry = new ChatEntry(input, output, LocalDateTime.now());
        addEntry(entry);
        return entry;
    }
    
    /**
     * Returns the current active log.
     * 
     * @return The current log
     */
    public ChatLog getCurrentLog() {
        return currentLog;
    }
    
    /**
     * Sets the current log.
     * 
     * @param log The log to set as current
     */
    public void setCurrentLog(ChatLog log) {
        if (log == null) {
            logger.warn("Attempted to set null log as current");
            return;
        }
        
        // If this log is not in our history, add it
        if (!logHistory.contains(log)) {
            logHistory.add(log);
        }
        
        currentLog = log;
        logger.info("Set current log to: {}", log);
    }
    
    /**
     * Returns the list of all logs in the history.
     * 
     * @return An unmodifiable list of chat logs
     */
    public List<ChatLog> getLogHistory() {
        return new ArrayList<>(logHistory);
    }
    
    /**
     * Clears all entries from the current log.
     */
    public void clearCurrentLog() {
        currentLog.setEntries(new ArrayList<>());
        logger.info("Cleared all entries from current log");
    }
    
    /**
     * Returns the number of entries in the current log.
     * 
     * @return The entry count
     */
    public int getCurrentLogEntryCount() {
        return currentLog.getEntryCount();
    }
}
