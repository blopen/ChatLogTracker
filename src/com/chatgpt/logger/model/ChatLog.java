package com.chatgpt.logger.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Represents a log of chat interactions.
 */
public class ChatLog implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String name;
    private LocalDateTime createdAt;
    private List<ChatEntry> entries;
    
    /**
     * Default constructor for serialization.
     */
    public ChatLog() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.entries = new ArrayList<>();
    }
    
    /**
     * Creates a new chat log with the given name.
     * 
     * @param name The name of the log
     */
    public ChatLog(String name) {
        this();
        this.name = name;
    }
    
    /**
     * Adds a new entry to the log.
     * 
     * @param entry The chat entry to add
     */
    public void addEntry(ChatEntry entry) {
        if (entry != null) {
            entries.add(entry);
        }
    }
    
    /**
     * Returns an unmodifiable view of the entries in this log.
     * 
     * @return The list of chat entries
     */
    public List<ChatEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }
    
    /**
     * Returns the raw entries list for modification by the service layer.
     * 
     * @return The modifiable list of chat entries
     */
    List<ChatEntry> getEntriesInternal() {
        return entries;
    }
    
    /**
     * Sets the entries list.
     * 
     * @param entries The new list of entries
     */
    public void setEntries(List<ChatEntry> entries) {
        this.entries = entries != null ? new ArrayList<>(entries) : new ArrayList<>();
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * Returns the number of entries in this log.
     * 
     * @return The entry count
     */
    public int getEntryCount() {
        return entries.size();
    }
    
    @Override
    public String toString() {
        return "ChatLog{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                ", entryCount=" + entries.size() +
                '}';
    }
}