package com.chatgpt.logger.util;

import com.chatgpt.logger.model.ChatEntry;
import com.chatgpt.logger.model.ChatLog;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Utility class for file operations related to logs.
 */
public class FileUtil {
    private static final Logger logger = LogManager.getLogger(FileUtil.class);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Saves a chat log to a JSON file.
     * 
     * @param log The log to save
     * @param file The file to save to
     * @return true if the save was successful, false otherwise
     */
    public static boolean saveLogToFile(ChatLog log, File file) {
        if (log == null || file == null) {
            logger.error("Cannot save log: log or file is null");
            return false;
        }
        
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            
            // Simple JSON serialization
            writer.write("{\n");
            writer.write("  \"id\": \"" + log.getId() + "\",\n");
            writer.write("  \"name\": \"" + log.getName() + "\",\n");
            writer.write("  \"createdAt\": \"" + log.getCreatedAt().format(DATE_FORMATTER) + "\",\n");
            writer.write("  \"entries\": [\n");
            
            boolean first = true;
            for (ChatEntry entry : log.getEntries()) {
                if (!first) {
                    writer.write(",\n");
                }
                first = false;
                
                writer.write("    {\n");
                writer.write("      \"timestamp\": \"" + entry.getTimestamp().format(DATE_FORMATTER) + "\",\n");
                writer.write("      \"input\": \"" + escapeJson(entry.getInput()) + "\",\n");
                writer.write("      \"output\": \"" + escapeJson(entry.getOutput()) + "\"\n");
                writer.write("    }");
            }
            
            writer.write("\n  ]\n");
            writer.write("}\n");
            
            logger.info("Successfully saved log to file: {}", file.getAbsolutePath());
            return true;
            
        } catch (IOException e) {
            logger.error("Error saving log to file: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Loads a chat log from a JSON file.
     * 
     * @param file The file to load from
     * @return An Optional containing the loaded ChatLog, or empty if loading failed
     */
    public static Optional<ChatLog> loadLogFromFile(File file) {
        if (file == null || !file.exists() || !file.isFile()) {
            logger.error("Cannot load log: file is null or does not exist");
            return Optional.empty();
        }
        
        // This implementation is simplified and would be enhanced with a proper JSON parsing library in production
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            
            // Simple parsing for demonstration purposes
            logger.info("This method would implement full JSON parsing in production");
            logger.info("Loading log file: {}", file.getAbsolutePath());
            
            // Return a default log for this demonstration
            ChatLog log = new ChatLog("Loaded log");
            log.addEntry(new ChatEntry("Example loaded input", "Example loaded output"));
            
            return Optional.of(log);
            
        } catch (IOException e) {
            logger.error("Error loading log from file: {}", e.getMessage(), e);
            return Optional.empty();
        }
    }
    
    /**
     * Exports a chat log to a CSV file.
     * 
     * @param log The log to export
     * @param file The CSV file to create
     * @return true if the export was successful, false otherwise
     */
    public static boolean exportLogAsCsv(ChatLog log, File file) {
        if (log == null || file == null) {
            logger.error("Cannot export log: log or file is null");
            return false;
        }
        
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            
            // Write CSV header
            writer.write("Timestamp,Input,Output\n");
            
            // Write each entry
            for (ChatEntry entry : log.getEntries()) {
                writer.write(String.format("\"%s\",\"%s\",\"%s\"\n", 
                        entry.getTimestamp().format(DATE_FORMATTER),
                        escapeCsv(entry.getInput()),
                        escapeCsv(entry.getOutput())));
            }
            
            logger.info("Successfully exported log as CSV to file: {}", file.getAbsolutePath());
            return true;
            
        } catch (IOException e) {
            logger.error("Error exporting log to CSV: {}", e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * Escapes special characters in a string for JSON serialization.
     * 
     * @param text The text to escape
     * @return The escaped text
     */
    private static String escapeJson(String text) {
        if (text == null) {
            return "";
        }
        
        return text.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
    
    /**
     * Escapes special characters in a string for CSV serialization.
     * 
     * @param text The text to escape
     * @return The escaped text
     */
    private static String escapeCsv(String text) {
        if (text == null) {
            return "";
        }
        
        return text.replace("\"", "\"\"");
    }
}
