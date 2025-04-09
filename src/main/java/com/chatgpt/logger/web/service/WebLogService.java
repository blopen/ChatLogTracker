package com.chatgpt.logger.web.service;

import com.chatgpt.logger.web.entity.ChatEntryEntity;
import com.chatgpt.logger.web.entity.ChatLogEntity;
import com.chatgpt.logger.web.model.ChatEntry;
import com.chatgpt.logger.web.model.ChatLog;
import com.chatgpt.logger.web.repository.ChatEntryRepository;
import com.chatgpt.logger.web.repository.ChatLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service zum Verwalten von Chat-Protokollen mit JPA-Datenbankunterstützung.
 * Bietet Funktionen zum Erstellen, Laden, Speichern und Löschen von Protokollen.
 */
@Service
public class WebLogService {
    
    @Autowired
    private ChatLogRepository chatLogRepository;
    
    @Autowired
    private ChatEntryRepository chatEntryRepository;
    
    /**
     * Erstellt ein neues Chat-Protokoll mit dem angegebenen Namen.
     * 
     * @param name Der Name des zu erstellenden Protokolls
     * @return Das erstellte Protokoll
     */
    @Transactional
    public ChatLog createNewLog(String name) {
        ChatLog newLog = new ChatLog(name);
        
        // Entity für die Datenbank erstellen
        ChatLogEntity entity = new ChatLogEntity(
                newLog.getId(),
                newLog.getName(),
                newLog.getCreatedAt()
        );
        
        // In Datenbank speichern
        chatLogRepository.save(entity);
        
        return newLog;
    }
    
    /**
     * Speichert einen Chat-Eintrag in einem bestimmten Protokoll.
     * 
     * @param logId Die ID des Protokolls
     * @param entry Der zu speichernde Chat-Eintrag
     * @return Das aktualisierte Protokoll oder null, wenn kein Protokoll mit der angegebenen ID gefunden wurde
     */
    @Transactional
    public ChatLog addEntryToLog(String logId, ChatEntry entry) {
        if (logId == null || entry == null) {
            return null;
        }
        
        // Protokoll in der Datenbank suchen
        Optional<ChatLogEntity> optLogEntity = chatLogRepository.findByExternalId(logId);
        if (optLogEntity.isEmpty()) {
            return null;
        }
        
        ChatLogEntity logEntity = optLogEntity.get();
        
        // Neuen Eintrag in der Datenbank erstellen
        ChatEntryEntity entryEntity = new ChatEntryEntity(
                entry.getInput(),
                entry.getOutput(),
                entry.getTimestamp(),
                logEntity
        );
        
        // Eintrag speichern
        chatEntryRepository.save(entryEntity);
        
        // Aktualisiertes Protokoll zurückgeben
        return convertToModel(logEntity);
    }
    
    /**
     * Gibt alle Chat-Protokolle zurück.
     * 
     * @return Eine Liste aller Chat-Protokolle
     */
    @Transactional(readOnly = true)
    public List<ChatLog> getAllLogs() {
        List<ChatLogEntity> entities = chatLogRepository.findAll();
        return entities.stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
    }
    
    /**
     * Findet ein Protokoll anhand seiner ID.
     * 
     * @param id Die ID des zu findenden Protokolls
     * @return Das Protokoll mit der angegebenen ID oder null, wenn keines gefunden wurde
     */
    @Transactional(readOnly = true)
    public ChatLog findLogById(String id) {
        if (id == null) {
            return null;
        }
        
        Optional<ChatLogEntity> optEntity = chatLogRepository.findByExternalId(id);
        return optEntity.map(this::convertToModel).orElse(null);
    }
    
    /**
     * Löscht ein Protokoll anhand seiner ID.
     * 
     * @param id Die ID des zu löschenden Protokolls
     * @return true, wenn das Protokoll erfolgreich gelöscht wurde, andernfalls false
     */
    @Transactional
    public boolean deleteLog(String id) {
        if (id == null) {
            return false;
        }
        
        Optional<ChatLogEntity> optEntity = chatLogRepository.findByExternalId(id);
        if (optEntity.isPresent()) {
            chatLogRepository.delete(optEntity.get());
            return true;
        }
        
        return false;
    }
    
    /**
     * Konvertiert eine ChatLogEntity in ein ChatLog-Modellobjekt.
     * 
     * @param entity Die zu konvertierende Entity
     * @return Das konvertierte Modellobjekt
     */
    private ChatLog convertToModel(ChatLogEntity entity) {
        if (entity == null) {
            return null;
        }
        
        ChatLog log = new ChatLog(entity.getName());
        log.setId(entity.getExternalId());
        log.setCreatedAt(entity.getCreatedAt());
        
        // Lade alle Einträge für dieses Protokoll
        List<ChatEntryEntity> entryEntities = chatEntryRepository.findByChatLogExternalIdOrderByTimestampAsc(entity.getExternalId());
        
        // Konvertiere die Einträge in Modellobjekte
        List<ChatEntry> entries = entryEntities.stream()
                .map(this::convertToModel)
                .collect(Collectors.toList());
        
        // Setze die Einträge im Protokoll
        log.setEntries(entries);
        
        return log;
    }
    
    /**
     * Konvertiert eine ChatEntryEntity in ein ChatEntry-Modellobjekt.
     * 
     * @param entity Die zu konvertierende Entity
     * @return Das konvertierte Modellobjekt
     */
    private ChatEntry convertToModel(ChatEntryEntity entity) {
        if (entity == null) {
            return null;
        }
        
        ChatEntry entry = new ChatEntry();
        entry.setInput(entity.getInput());
        entry.setOutput(entity.getOutput());
        entry.setTimestamp(entity.getTimestamp());
        
        return entry;
    }
}