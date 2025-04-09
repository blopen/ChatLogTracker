package com.chatgpt.logger.web.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * JPA Entity für einen einzelnen Chat-Eintrag in der Datenbank.
 */
@Entity
@Table(name = "chat_entries")
public class ChatEntryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "input", columnDefinition = "TEXT")
    private String input;

    @Column(name = "output", columnDefinition = "TEXT")
    private String output;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_log_id", nullable = false)
    @JsonBackReference
    private ChatLogEntity chatLog;

    /**
     * Default Konstruktor für JPA.
     */
    public ChatEntryEntity() {
        this.timestamp = LocalDateTime.now();
    }

    /**
     * Konstruktor mit allen Feldern.
     */
    public ChatEntryEntity(String input, String output, LocalDateTime timestamp, ChatLogEntity chatLog) {
        this.input = input;
        this.output = output;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
        this.chatLog = chatLog;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public ChatLogEntity getChatLog() {
        return chatLog;
    }

    public void setChatLog(ChatLogEntity chatLog) {
        this.chatLog = chatLog;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatEntryEntity that = (ChatEntryEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ChatEntryEntity{" +
                "id=" + id +
                ", timestamp=" + timestamp +
                ", input='" + (input != null ? input.substring(0, Math.min(input.length(), 30)) + "..." : "null") + '\'' +
                '}';
    }
}