package com.chatgpt.logger.service;

import com.chatgpt.logger.model.ChatEntry;
import com.chatgpt.logger.model.ChatLog;
import com.chatgpt.logger.util.FileUtil;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class for managing chat logs and entries.
 */
public class LogService {
    private final Map<String, ChatLog> logs;
    private ChatLog activeLog;
    private final FileUtil fileUtil;

    /**
     * Creates a new LogService instance.
     */
    public LogService() {
        this.logs = new HashMap<>();
        this.fileUtil = new FileUtil();
        loadLogs();
    }

    /**
     * Loads existing logs from storage.
     */
    private void loadLogs() {
        try {
            List<ChatLog> loadedLogs = fileUtil.loadLogs();
            for (ChatLog log : loadedLogs) {
                logs.put(log.getId(), log);
            }
            
            if (!logs.isEmpty()) {
                // Set the first log as active by default
                activeLog = logs.values().iterator().next();
            } else {
                // Create a default log if none exists
                createLog("Default Log");
            }
        } catch (IOException e) {
            System.err.println("Failed to load logs: " + e.getMessage());
            // Create a default log if loading fails
            createLog("Default Log");
        }
    }

    /**
     * Saves all logs to storage.
     */
    private void saveLogs() {
        try {
            fileUtil.saveLogs(new ArrayList<>(logs.values()));
        } catch (IOException e) {
            System.err.println("Failed to save logs: " + e.getMessage());
        }
    }

    /**
     * Returns all chat logs.
     *
     * @return List of all chat logs
     */
    public List<ChatLog> getAllLogs() {
        return new ArrayList<>(logs.values());
    }

    /**
     * Returns the active chat log.
     *
     * @return The active chat log
     */
    public ChatLog getActiveLog() {
        return activeLog;
    }

    /**
     * Sets the active chat log.
     *
     * @param id The ID of the log to make active
     * @return The newly active log
     * @throws NoSuchElementException if no log with the given ID exists
     */
    public ChatLog setActiveLog(String id) {
        ChatLog log = logs.get(id);
        if (log == null) {
            throw new NoSuchElementException("No log found with ID: " + id);
        }
        activeLog = log;
        return activeLog;
    }

    /**
     * Returns a chat log by its ID.
     *
     * @param id The ID of the log to retrieve
     * @return An Optional containing the log, or empty if not found
     */
    public Optional<ChatLog> getLogById(String id) {
        return Optional.ofNullable(logs.get(id));
    }

    /**
     * Creates a new chat log with the given name.
     *
     * @param name The name for the new log
     * @return The newly created log
     */
    public ChatLog createLog(String name) {
        ChatLog log = new ChatLog(name != null && !name.trim().isEmpty() ? name : "Chat Log " + (logs.size() + 1));
        logs.put(log.getId(), log);
        
        // Set as active if this is the first log
        if (activeLog == null) {
            activeLog = log;
        }
        
        saveLogs();
        return log;
    }

    /**
     * Deletes a log with the given ID.
     *
     * @param id The ID of the log to delete
     * @return true if the log was deleted, false if it didn't exist
     */
    public boolean deleteLog(String id) {
        ChatLog removed = logs.remove(id);
        if (removed != null) {
            // If we removed the active log, set another one as active
            if (activeLog != null && activeLog.getId().equals(id)) {
                activeLog = logs.isEmpty() ? null : logs.values().iterator().next();
            }
            saveLogs();
            return true;
        }
        return false;
    }

    /**
     * Adds a chat entry to the specified log or the active log.
     *
     * @param entry The entry to add
     * @param logId The ID of the log to add to, or null for the active log
     * @return The added entry
     * @throws IllegalArgumentException if entry is null or has missing fields
     * @throws NoSuchElementException if no log with the given ID exists and no active log
     */
    public ChatEntry addEntry(ChatEntry entry, String logId) {
        if (entry == null || entry.getInput() == null || entry.getOutput() == null) {
            throw new IllegalArgumentException("Entry must have both input and output");
        }

        ChatLog targetLog;
        if (logId != null && !logId.trim().isEmpty()) {
            targetLog = logs.get(logId);
            if (targetLog == null) {
                throw new NoSuchElementException("No log found with ID: " + logId);
            }
        } else {
            if (activeLog == null) {
                throw new NoSuchElementException("No active log set");
            }
            targetLog = activeLog;
        }

        targetLog.addEntry(entry);
        saveLogs();
        return entry;
    }

    /**
     * Returns all chat entries from all logs.
     *
     * @return List of all chat entries
     */
    public List<ChatEntry> getAllEntries() {
        return logs.values().stream()
                .flatMap(log -> log.getEntries().stream())
                .collect(Collectors.toList());
    }

    /**
     * Returns the total number of chat logs.
     *
     * @return The log count
     */
    public int getLogCount() {
        return logs.size();
    }

    /**
     * Returns the total number of chat entries across all logs.
     *
     * @return The total entry count
     */
    public int getTotalEntryCount() {
        return logs.values().stream()
                .mapToInt(ChatLog::getEntryCount)
                .sum();
    }
    
    /**
     * Exports a log to a file.
     * 
     * @param log The log to export
     * @param filePath The file path to export to
     * @throws IOException if an I/O error occurs
     */
    public void exportLog(ChatLog log, String filePath) throws IOException {
        fileUtil.exportLog(log, filePath);
    }
    
    /**
     * Imports a log from a file and adds it to the stored logs.
     * 
     * @param filePath The file path to import from
     * @return The imported log
     * @throws IOException if an I/O error occurs
     */
    public ChatLog importLog(String filePath) throws IOException {
        ChatLog imported = fileUtil.importLog(filePath);
        // Ensure unique ID for the imported log
        imported.setId(UUID.randomUUID().toString());
        logs.put(imported.getId(), imported);
        saveLogs();
        return imported;
    }
}