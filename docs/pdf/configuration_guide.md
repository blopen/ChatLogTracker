# ChatGPT Logger - Konfigurationsanleitung

## Einführung

Diese Anleitung beschreibt die verschiedenen Konfigurationsmöglichkeiten des ChatGPT Loggers. Sie erfahren, wie Sie die Anwendung optimal für Ihre Anforderungen anpassen können.

## Inhaltsverzeichnis

1. [Konfigurationsdateien](#konfigurationsdateien)
2. [Grundlegende Konfiguration](#grundlegende-konfiguration)
3. [Datenbankeinstellungen](#datenbankeinstellungen)
4. [Logging-Konfiguration](#logging-konfiguration)
5. [Web-Server-Konfiguration](#web-server-konfiguration)
6. [Profilbasierte Konfiguration](#profilbasierte-konfiguration)
7. [Sicherheitseinstellungen](#sicherheitseinstellungen)
8. [Performance-Optimierung](#performance-optimierung)
9. [Umgebungsvariablen](#umgebungsvariablen)
10. [Erweiterte Konfigurationen](#erweiterte-konfigurationen)

## Konfigurationsdateien

Der ChatGPT Logger verwendet das Spring Boot-Konfigurationssystem. Die Hauptkonfigurationsdateien sind:

- `application.properties`: Hauptkonfigurationsdatei
- `application-dev.properties`: Entwicklungsumgebung
- `application-prod.properties`: Produktionsumgebung
- `application-test.properties`: Testumgebung
- `application-openshift.properties`: OpenShift-Umgebung

Diese Dateien befinden sich im Verzeichnis `src/main/resources/` oder können extern im Startverzeichnis der Anwendung platziert werden.

## Grundlegende Konfiguration

### Anwendungsname und Beschreibung

```properties
# Anwendungsname
spring.application.name=ChatGPT Logger

# Anwendungsbeschreibung (für Actuator)
info.app.description=ChatGPT Interaction Logger
info.app.version=1.0.0
```

### Standardsprache und Zeitzone

```properties
# Standardsprache
spring.web.locale=de

# Zeitzone
spring.jackson.time-zone=Europe/Berlin
```

## Datenbankeinstellungen

Der ChatGPT Logger verwendet standardmäßig eine H2-Datenbank.

### Grundkonfiguration

```properties
# H2-Datenbank-Konfiguration
spring.datasource.url=jdbc:h2:file:./data/chatgpt-logger-db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

### JPA-Einstellungen

```properties
# Schema-Generierung
spring.jpa.hibernate.ddl-auto=update

# SQL-Logging
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

# Batchverarbeitung für bessere Performance
spring.jpa.properties.hibernate.jdbc.batch_size=20
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.order_updates=true
```

### H2-Konsolen-Zugriff

```properties
# H2-Konsole aktivieren/deaktivieren
spring.h2.console.enabled=true

# Pfad zur H2-Konsole
spring.h2.console.path=/h2-console

# Auf alle Interfaces binden (Vorsicht in Produktionsumgebungen!)
spring.h2.console.settings.web-allow-others=false
```

## Logging-Konfiguration

### Log-Level

```properties
# Root-Level (übergreifendes Log-Level)
logging.level.root=INFO

# Paket-spezifische Log-Level
logging.level.com.chatgpt.logger=DEBUG
logging.level.org.springframework=WARN
logging.level.org.hibernate=ERROR
```

### Log-Datei

```properties
# Log in Datei schreiben
logging.file.name=logs/chatgpt-logger.log

# Maximale Dateigröße
logging.file.max-size=10MB

# Maximale Anzahl an Backup-Dateien
logging.file.max-history=10

# Log-Pattern für Dateien
logging.pattern.file=%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n
```

### Log-Rotation

Für eine erweiterte Log-Rotation können Sie Logback direkt konfigurieren. Erstellen Sie eine Datei `src/main/resources/logback-spring.xml`:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <include resource="org/springframework/boot/logging/logback/base.xml"/>
    
    <appender name="ROLLING-FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>logs/chatgpt-logger.log</file>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <fileNamePattern>logs/chatgpt-logger.%d{yyyy-MM-dd}.log</fileNamePattern>
            <maxHistory>30</maxHistory>
        </rollingPolicy>
        <encoder>
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>
    
    <root level="INFO">
        <appender-ref ref="ROLLING-FILE" />
    </root>
    
    <logger name="com.chatgpt.logger" level="DEBUG" additivity="false">
        <appender-ref ref="ROLLING-FILE" />
        <appender-ref ref="CONSOLE" />
    </logger>
</configuration>
```

## Web-Server-Konfiguration

### Grundlegende Server-Einstellungen

```properties
# Server-Port
server.port=5000

# Server auf alle Interfaces binden
server.address=0.0.0.0

# Kontextpfad (z.B. für Deployment unter /chatgpt)
server.servlet.context-path=/

# Session-Timeout (in Minuten)
server.servlet.session.timeout=30m
```

### Kompression

```properties
# HTTP-Kompression aktivieren
server.compression.enabled=true

# MIME-Typen, die komprimiert werden sollen
server.compression.mime-types=application/json,application/xml,text/html,text/xml,text/plain

# Mindestgröße für Kompression
server.compression.min-response-size=2048
```

### Verschlüsselung (SSL/TLS)

```properties
# SSL aktivieren
server.ssl.enabled=true

# Keystore-Konfiguration
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=your-keystore-password
server.ssl.key-store-type=PKCS12
server.ssl.key-alias=tomcat

# SSL-Port
server.port=8443
```

## Profilbasierte Konfiguration

Spring Boot unterstützt verschiedene Profile für unterschiedliche Umgebungen.

### Profil aktivieren

Beim Start der Anwendung:

```bash
java -jar logger-1.0-SNAPSHOT.jar --spring.profiles.active=prod
```

Oder in der `application.properties`:

```properties
spring.profiles.active=prod
```

### Profilspezifische Eigenschaften

Um Eigenschaften nur für bestimmte Profile zu definieren, verwenden Sie separate Dateien wie `application-prod.properties` oder spezifizieren Sie die Eigenschaften direkt im Code.

### Beispiel: Produktionseinstellungen

`application-prod.properties`:
```properties
# Keine H2-Konsole in Produktion
spring.h2.console.enabled=false

# Niedrigeres Log-Level
logging.level.root=WARN
logging.level.com.chatgpt.logger=INFO

# Performance-Optimierungen
spring.jpa.show-sql=false
```

## Sicherheitseinstellungen

### CORS-Konfiguration

```properties
# CORS aktivieren
spring.web.cors.enabled=true

# Erlaubte Origins
spring.web.cors.allowed-origins=https://your-frontend-domain.com

# Erlaubte Methoden
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE

# Erlaubte Header
spring.web.cors.allowed-headers=Authorization,Content-Type
```

### Content Security Policy (CSP)

Kann durch einen Filter konfiguriert werden. In Ihrer `WebConfig`-Klasse:

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Bean
    public FilterRegistrationBean<Filter> contentSecurityPolicyFilter() {
        FilterRegistrationBean<Filter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter((request, response, chain) -> {
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            httpResponse.setHeader("Content-Security-Policy", 
                "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline';");
            chain.doFilter(request, response);
        });
        registrationBean.addUrlPatterns("/*");
        return registrationBean;
    }
}
```

## Performance-Optimierung

### Caching-Konfiguration

```properties
# Thymeleaf-Cache in Produktion aktivieren
spring.thymeleaf.cache=true

# HTTP-Caching-Header
spring.web.resources.cache.cachecontrol.max-age=3600
spring.web.resources.cache.cachecontrol.cache-public=true

# JPA-Caching
spring.jpa.properties.hibernate.cache.use_second_level_cache=true
spring.jpa.properties.hibernate.cache.region.factory_class=org.hibernate.cache.jcache.JCacheRegionFactory
```

### JVM-Einstellungen

Diese werden als JVM-Parameter beim Start der Anwendung übergeben:

```bash
java -Xms512m -Xmx1024m -XX:+UseG1GC -jar logger-1.0-SNAPSHOT.jar
```

Die wichtigsten Parameter:
- `-Xms`: Anfängliche Heap-Größe
- `-Xmx`: Maximale Heap-Größe
- `-XX:+UseG1GC`: Garbage-Collector-Algorithmus

## Umgebungsvariablen

Anstatt Konfigurationen in Dateien zu definieren, können Sie auch Umgebungsvariablen verwenden:

```bash
export SERVER_PORT=8080
export SPRING_DATASOURCE_PASSWORD=secure_password
export SPRING_PROFILES_ACTIVE=prod
java -jar logger-1.0-SNAPSHOT.jar
```

Die Umgebungsvariablen überschreiben die Einstellungen in den Properties-Dateien.

## Erweiterte Konfigurationen

### Benutzerdefinierte Banner

Erstellen Sie eine Datei `src/main/resources/banner.txt` mit ASCII-Art oder Text, der beim Start angezeigt werden soll:

```
   ____   _           _    ____ ____ _____   _
  / ___| | |__   __ _| |_ / ___|  _ \_   _| | |    ___   __ _  __ _  ___ _ __
 | |     | '_ \ / _` | __| |  _| |_) || |   | |   / _ \ / _` |/ _` |/ _ \ '__|
 | |___  | | | | (_| | |_| |_| |  __/ | |   | |__| (_) | (_| | (_| |  __/ |
  \____| |_| |_|\__,_|\__|\____|_|    |_|   |_____\___/ \__, |\__, |\___|_|
                                                        |___/ |___/
```

### Actuator-Konfiguration

Spring Boot Actuator bietet Endpunkte für das Monitoring:

```properties
# Actuator aktivieren
management.endpoints.web.exposure.include=health,info,metrics,prometheus
management.endpoint.health.show-details=always

# Anwendungsinformationen
info.app.name=ChatGPT Logger
info.app.description=Application for logging ChatGPT interactions
info.app.version=1.0.0
info.app.license=Lopez.codes License
```

### Internationalisierung (i18n)

```properties
# Standardsprache
spring.web.locale=de

# Nachrichtendateien
spring.messages.basename=i18n/messages

# Encoding
spring.messages.encoding=UTF-8

# Cache-Lifetime in Sekunden (-1 = immer cachen)
spring.messages.cache-duration=3600
```

Erstellen Sie dann Nachrichtendateien:
- `src/main/resources/i18n/messages.properties` (Default)
- `src/main/resources/i18n/messages_de.properties` (Deutsch)
- `src/main/resources/i18n/messages_en.properties` (Englisch)