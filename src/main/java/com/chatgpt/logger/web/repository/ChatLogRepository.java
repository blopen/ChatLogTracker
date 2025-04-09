package com.chatgpt.logger.web.repository;

import com.chatgpt.logger.web.entity.ChatLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository für den Datenbankzugriff auf ChatLog-Entitäten.
 */
@Repository
public interface ChatLogRepository extends JpaRepository<ChatLogEntity, Long> {
    
    /**
     * Findet ein ChatLog anhand seiner externen ID.
     */
    Optional<ChatLogEntity> findByExternalId(String externalId);
    
    /**
     * Prüft, ob ein ChatLog mit der angegebenen externen ID existiert.
     */
    boolean existsByExternalId(String externalId);
}