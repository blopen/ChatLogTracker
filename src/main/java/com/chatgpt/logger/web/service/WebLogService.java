package com.chatgpt.logger.web.service;

import com.chatgpt.logger.web.model.ChatEntry;
import com.chatgpt.logger.web.model.ChatLog;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service zum Verwalten von Chat-Protokollen.
 * Bietet Funktionen zum Erstellen, Laden, Speichern und Löschen von Protokollen.
 */
@Service
public class WebLogService {
    
    private static final String LOGS_DIRECTORY = "logs";
    private static final String FILE_EXTENSION = ".json";
    
    private final ObjectMapper objectMapper;
    private List<ChatLog> chatLogs;
    
    /**
     * Erstellt eine neue Instanz des LogService.
     */
    public WebLogService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.chatLogs = new ArrayList<>();
    }
    
    /**
     * Initialisiert den Service nach der Erstellung.
     * Lädt alle vorhandenen Chat-Protokolle aus dem Dateisystem.
     */
    @PostConstruct
    public void init() {
        try {
            loadAllLogs();
        } catch (IOException e) {
            System.err.println("Konnte Chat-Protokolle nicht laden: " + e.getMessage());
        }
    }
    
    /**
     * Erstellt ein neues Chat-Protokoll mit dem angegebenen Namen.
     * 
     * @param name Der Name des zu erstellenden Protokolls
     * @return Das erstellte Protokoll
     */
    public ChatLog createNewLog(String name) {
        ChatLog log = new ChatLog(name);
        chatLogs.add(log);
        try {
            saveLog(log);
        } catch (IOException e) {
            System.err.println("Konnte neues Protokoll nicht speichern: " + e.getMessage());
        }
        return log;
    }
    
    /**
     * Speichert einen Chat-Eintrag in einem bestimmten Protokoll.
     * 
     * @param logId Die ID des Protokolls
     * @param entry Der zu speichernde Chat-Eintrag
     * @return Das aktualisierte Protokoll oder null, wenn kein Protokoll mit der angegebenen ID gefunden wurde
     */
    public ChatLog addEntryToLog(String logId, ChatEntry entry) {
        ChatLog log = findLogById(logId);
        if (log != null && entry != null) {
            log.addEntry(entry);
            try {
                saveLog(log);
            } catch (IOException e) {
                System.err.println("Konnte aktualisierten Eintrag nicht speichern: " + e.getMessage());
            }
            return log;
        }
        return null;
    }
    
    /**
     * Gibt alle Chat-Protokolle zurück.
     * 
     * @return Eine unveränderbare Liste aller Chat-Protokolle
     */
    public List<ChatLog> getAllLogs() {
        return Collections.unmodifiableList(chatLogs);
    }
    
    /**
     * Findet ein Protokoll anhand seiner ID.
     * 
     * @param id Die ID des zu findenden Protokolls
     * @return Das Protokoll mit der angegebenen ID oder null, wenn keines gefunden wurde
     */
    public ChatLog findLogById(String id) {
        if (id == null) {
            return null;
        }
        return chatLogs.stream()
                .filter(log -> id.equals(log.getId()))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Löscht ein Protokoll anhand seiner ID.
     * 
     * @param id Die ID des zu löschenden Protokolls
     * @return true, wenn das Protokoll erfolgreich gelöscht wurde, andernfalls false
     */
    public boolean deleteLog(String id) {
        ChatLog log = findLogById(id);
        if (log != null) {
            chatLogs.remove(log);
            try {
                Files.deleteIfExists(getLogFilePath(log));
                return true;
            } catch (IOException e) {
                System.err.println("Konnte Protokolldatei nicht löschen: " + e.getMessage());
            }
        }
        return false;
    }
    
    /**
     * Speichert ein Chat-Protokoll auf der Festplatte.
     * 
     * @param log Das zu speichernde Protokoll
     * @throws IOException Wenn beim Speichern ein Fehler auftritt
     */
    private void saveLog(ChatLog log) throws IOException {
        if (log == null) {
            return;
        }
        
        File directory = new File(LOGS_DIRECTORY);
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Konnte Protokollverzeichnis nicht erstellen");
        }
        
        Path filePath = getLogFilePath(log);
        objectMapper.writeValue(filePath.toFile(), log);
    }
    
    /**
     * Lädt alle Chat-Protokolle aus dem Dateisystem.
     * 
     * @throws IOException Wenn beim Laden ein Fehler auftritt
     */
    private void loadAllLogs() throws IOException {
        File directory = new File(LOGS_DIRECTORY);
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Konnte Protokollverzeichnis nicht erstellen");
        }
        
        List<ChatLog> loadedLogs = new ArrayList<>();
        
        if (directory.exists() && directory.isDirectory()) {
            File[] files = directory.listFiles((dir, name) -> name.endsWith(FILE_EXTENSION));
            if (files != null) {
                for (File file : files) {
                    try {
                        ChatLog log = objectMapper.readValue(file, ChatLog.class);
                        loadedLogs.add(log);
                    } catch (IOException e) {
                        System.err.println("Konnte Protokoll nicht laden: " + file.getName() + " - " + e.getMessage());
                    }
                }
            }
        }
        
        this.chatLogs = loadedLogs;
    }
    
    /**
     * Gibt den Dateipfad für ein Chat-Protokoll zurück.
     * 
     * @param log Das Chat-Protokoll
     * @return Der Pfad zur JSON-Datei für das Protokoll
     */
    private Path getLogFilePath(ChatLog log) {
        return Paths.get(LOGS_DIRECTORY, log.getId() + FILE_EXTENSION);
    }
}