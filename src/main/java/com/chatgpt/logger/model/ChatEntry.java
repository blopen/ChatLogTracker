package com.chatgpt.logger.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a single chat interaction with input and output.
 */
public class ChatEntry implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String input;
    private String output;
    private LocalDateTime timestamp;
    
    /**
     * Default constructor for serialization.
     */
    public ChatEntry() {
        this.timestamp = LocalDateTime.now();
    }
    
    /**
     * Creates a new chat entry with the specified input, output and timestamp.
     * 
     * @param input The user's input to ChatGPT
     * @param output The response from ChatGPT
     * @param timestamp When the interaction occurred
     */
    public ChatEntry(String input, String output, LocalDateTime timestamp) {
        this.input = input;
        this.output = output;
        this.timestamp = timestamp;
    }
    
    /**
     * Creates a new chat entry with the current timestamp.
     * 
     * @param input The user's input to ChatGPT
     * @param output The response from ChatGPT
     */
    public ChatEntry(String input, String output) {
        this(input, output, LocalDateTime.now());
    }
    
    public String getInput() {
        return input;
    }
    
    public void setInput(String input) {
        this.input = input;
    }
    
    public String getOutput() {
        return output;
    }
    
    public void setOutput(String output) {
        this.output = output;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatEntry chatEntry = (ChatEntry) o;
        return Objects.equals(input, chatEntry.input) &&
               Objects.equals(output, chatEntry.output) &&
               Objects.equals(timestamp, chatEntry.timestamp);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(input, output, timestamp);
    }
    
    @Override
    public String toString() {
        return "ChatEntry{" +
                "timestamp=" + timestamp +
                ", input='" + (input != null ? input.substring(0, Math.min(input.length(), 30)) + "..." : "null") + '\'' +
                ", output='" + (output != null ? output.substring(0, Math.min(output.length(), 30)) + "..." : "null") + '\'' +
                '}';
    }
}