package com.chatgpt.logger.web.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Überprüft die Datenbankverbindung beim Start und gibt Verbindungsinformationen aus.
 */
@Configuration
public class DatabaseInitializer {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseInitializer.class);
    
    @Autowired
    private Environment env;
    
    /**
     * Überprüft die Datenbankverbindung und initialisiert die Datenbank bei Bedarf.
     */
    @Bean
    public CommandLineRunner checkDatabaseConnection(JdbcTemplate jdbcTemplate) {
        return args -> {
            try {
                LOGGER.info("Überprüfe Datenbankverbindung...");
                
                // Überprüfen, ob die Verbindung funktioniert
                String dbProduct = jdbcTemplate.queryForObject("SELECT H2VERSION() FROM DUAL", String.class);
                LOGGER.info("Verbindung zur Datenbank hergestellt. Version: {}", dbProduct);
                
                // Prüfen, ob Tabellen existieren
                String dbUrl = env.getProperty("spring.datasource.url", "");
                LOGGER.info("Datenbank-URL: {}", dbUrl);
                
                // Warnung, falls In-Memory-Datenbank verwendet wird
                if (dbUrl.contains(":mem:")) {
                    LOGGER.warn("In-Memory-Datenbank wird verwendet. Alle Daten gehen beim Neustart verloren!");
                } else {
                    LOGGER.info("Persistente Datenbankverbindung aktiv. Daten bleiben zwischen Neustarts erhalten.");
                }
                
            } catch (Exception e) {
                LOGGER.error("Fehler bei der Überprüfung der Datenbankverbindung: {}", e.getMessage());
            }
        };
    }
}