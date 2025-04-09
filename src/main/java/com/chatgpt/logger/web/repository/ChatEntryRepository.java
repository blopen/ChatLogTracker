package com.chatgpt.logger.web.repository;

import com.chatgpt.logger.web.entity.ChatEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository für den Datenbankzugriff auf ChatEntry-Entitäten.
 */
@Repository
public interface ChatEntryRepository extends JpaRepository<ChatEntryEntity, Long> {
    
    /**
     * Findet alle Chat-Einträge für ein bestimmtes ChatLog.
     */
    List<ChatEntryEntity> findByChatLogExternalIdOrderByTimestampAsc(String chatLogExternalId);
    
    /**
     * Zählt die Anzahl der Einträge für ein bestimmtes ChatLog.
     */
    long countByChatLogExternalId(String chatLogExternalId);
}