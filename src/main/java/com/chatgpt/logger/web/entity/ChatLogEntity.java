package com.chatgpt.logger.web.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * JPA Entity für ein Chat-Protokoll in der Datenbank.
 */
@Entity
@Table(name = "chat_logs")
public class ChatLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "external_id", unique = true, nullable = false)
    private String externalId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "chatLog", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ChatEntryEntity> entries = new ArrayList<>();

    /**
     * Default Konstruktor für JPA.
     */
    public ChatLogEntity() {
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Konstruktor mit allen Feldern.
     */
    public ChatLogEntity(String externalId, String name, LocalDateTime createdAt) {
        this.externalId = externalId;
        this.name = name;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    /**
     * Fügt einen Chat-Eintrag zu diesem Protokoll hinzu.
     */
    public void addEntry(ChatEntryEntity entry) {
        if (entry != null) {
            entries.add(entry);
            entry.setChatLog(this);
        }
    }

    /**
     * Entfernt einen Chat-Eintrag aus diesem Protokoll.
     */
    public void removeEntry(ChatEntryEntity entry) {
        if (entry != null) {
            entries.remove(entry);
            entry.setChatLog(null);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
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

    public List<ChatEntryEntity> getEntries() {
        return entries;
    }

    public void setEntries(List<ChatEntryEntity> entries) {
        this.entries = entries;
    }

    /**
     * Gibt die Anzahl der Einträge in diesem Protokoll zurück.
     */
    @Transient
    public int getEntryCount() {
        return entries.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatLogEntity that = (ChatLogEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(externalId, that.externalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, externalId);
    }

    @Override
    public String toString() {
        return "ChatLogEntity{" +
                "id=" + id +
                ", externalId='" + externalId + '\'' +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                ", entriesCount=" + getEntryCount() +
                '}';
    }
}