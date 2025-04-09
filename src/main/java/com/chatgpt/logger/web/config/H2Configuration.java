package com.chatgpt.logger.web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;

/**
 * Konfigurationsklasse für die H2-Datenbank.
 * Zeigt die H2-Konsolen-URL beim Anwendungsstart an.
 */
@Configuration
public class H2Configuration {

    private static final Logger LOGGER = LoggerFactory.getLogger(H2Configuration.class);
    
    private final Environment env;
    
    public H2Configuration(Environment env) {
        this.env = env;
    }
    
    /**
     * Loggt die URL der H2-Konsole beim Anwendungsstart.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void displayH2ConsoleInfo() {
        String h2ConsoleEnabled = env.getProperty("spring.h2.console.enabled");
        
        if (Boolean.parseBoolean(h2ConsoleEnabled)) {
            String port = env.getProperty("server.port", "8080");
            String path = env.getProperty("spring.h2.console.path", "/h2-console");
            String url = env.getProperty("spring.datasource.url", "");
            
            LOGGER.info("H2 Console ist aktiviert und unter http://localhost:{}{} verfügbar", port, path);
            LOGGER.info("Datenbank-URL: {}", url);
            LOGGER.info("Nutzername: {}", env.getProperty("spring.datasource.username", "sa"));
            LOGGER.info("Passwort: {}", env.getProperty("spring.datasource.password", "password"));
        }
    }
}