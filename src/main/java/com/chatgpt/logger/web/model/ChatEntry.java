package com.chatgpt.logger.web.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Repräsentiert eine einzelne Chat-Interaktion mit Eingabe und Ausgabe.
 */
public class ChatEntry implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @JsonProperty("input")
    private String input;
    
    @JsonProperty("output")
    private String output;
    
    @JsonProperty("timestamp")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    
    /**
     * Standardkonstruktor für die Serialisierung.
     */
    public ChatEntry() {
        this.timestamp = LocalDateTime.now();
    }
    
    /**
     * Erstellt einen neuen Chat-Eintrag mit den angegebenen Parametern.
     * 
     * @param input Die Eingabe des Benutzers an ChatGPT
     * @param output Die Antwort von ChatGPT
     * @param timestamp Wann die Interaktion stattgefunden hat
     */
    public ChatEntry(String input, String output, LocalDateTime timestamp) {
        this.input = input;
        this.output = output;
        this.timestamp = timestamp;
    }
    
    /**
     * Erstellt einen neuen Chat-Eintrag mit dem aktuellen Zeitstempel.
     * 
     * @param input Die Eingabe des Benutzers an ChatGPT
     * @param output Die Antwort von ChatGPT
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