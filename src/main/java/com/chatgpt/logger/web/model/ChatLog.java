package com.chatgpt.logger.web.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Repräsentiert ein Protokoll von Chat-Interaktionen.
 */
public class ChatLog implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("createdAt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonProperty("entries")
    private List<ChatEntry> entries;
    
    /**
     * Standardkonstruktor für die Serialisierung.
     */
    public ChatLog() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.entries = new ArrayList<>();
    }
    
    /**
     * Erstellt ein neues Chat-Protokoll mit dem angegebenen Namen.
     * 
     * @param name Der Name des Protokolls
     */
    public ChatLog(String name) {
        this();
        this.name = name;
    }
    
    /**
     * Fügt einen neuen Eintrag zum Protokoll hinzu.
     * 
     * @param entry Der Chat-Eintrag, der hinzugefügt werden soll
     */
    public void addEntry(ChatEntry entry) {
        if (entry != null) {
            entries.add(entry);
        }
    }
    
    /**
     * Gibt eine unveränderbare Ansicht der Einträge in diesem Protokoll zurück.
     * 
     * @return Die Liste der Chat-Einträge
     */
    public List<ChatEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }
    
    /**
     * Gibt die Roheinträgsliste zur Änderung durch die Serviceebene zurück.
     * 
     * @return Die veränderbare Liste der Chat-Einträge
     */
    @JsonIgnore
    List<ChatEntry> getEntriesInternal() {
        return entries;
    }
    
    /**
     * Setzt die Einträgsliste.
     * 
     * @param entries Die neue Liste von Einträgen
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
     * Gibt die Anzahl der Einträge in diesem Protokoll zurück.
     * 
     * @return Die Eintragsanzahl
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