package com.chatgpt.logger.util;

import com.chatgpt.logger.model.ChatLog;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for file operations.
 * Uses simple Java serialization for persistence.
 */
public class FileUtil {
    private static final String DATA_DIR = "data";
    private static final String LOGS_FILE = "chat_logs.ser";

    /**
     * Creates a new FileUtil instance.
     * Ensures the data directory exists.
     */
    public FileUtil() {
        // Create data directory if it doesn't exist
        try {
            Path dataPath = Paths.get(DATA_DIR);
            if (!Files.exists(dataPath)) {
                Files.createDirectories(dataPath);
            }
        } catch (IOException e) {
            System.err.println("Failed to create data directory: " + e.getMessage());
        }
    }

    /**
     * Saves chat logs to file.
     *
     * @param logs The list of logs to save
     * @throws IOException if an I/O error occurs
     */
    public void saveLogs(List<ChatLog> logs) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(new File(DATA_DIR, LOGS_FILE)))) {
            out.writeObject(logs);
        }
    }

    /**
     * Loads chat logs from file.
     *
     * @return The list of loaded logs
     * @throws IOException if an I/O error occurs
     */
    @SuppressWarnings("unchecked")
    public List<ChatLog> loadLogs() throws IOException {
        File file = new File(DATA_DIR, LOGS_FILE);
        if (file.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(file))) {
                return (List<ChatLog>) in.readObject();
            } catch (ClassNotFoundException e) {
                throw new IOException("Failed to deserialize logs: " + e.getMessage(), e);
            }
        }
        return new ArrayList<>();
    }

    /**
     * Exports a chat log to a specified file.
     *
     * @param log The log to export
     * @param filePath The file path to export to
     * @throws IOException if an I/O error occurs
     */
    public void exportLog(ChatLog log, String filePath) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(new File(filePath)))) {
            out.writeObject(log);
        }
    }

    /**
     * Imports a chat log from a specified file.
     *
     * @param filePath The file path to import from
     * @return The imported chat log
     * @throws IOException if an I/O error occurs
     */
    public ChatLog importLog(String filePath) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(new File(filePath)))) {
            return (ChatLog) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Failed to deserialize log: " + e.getMessage(), e);
        }
    }
}