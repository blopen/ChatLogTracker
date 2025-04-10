# ChatGPT Logger - Entwickleranleitung

## Einführung

Diese Anleitung richtet sich an Entwickler, die den ChatGPT Logger erweitern, anpassen oder dazu beitragen möchten. Sie bietet einen Überblick über die Codebasis, Architektur und die wichtigsten Entwicklungsprozesse.

## Inhaltsverzeichnis

1. [Entwicklungsumgebung einrichten](#entwicklungsumgebung-einrichten)
2. [Architekturüberblick](#architekturüberblick)
3. [Projektstruktur](#projektstruktur)
4. [Hauptkomponenten](#hauptkomponenten)
5. [Datenmodell](#datenmodell)
6. [API-Entwicklung](#api-entwicklung)
7. [Datenbankzugriff](#datenbankzugriff)
8. [Frontend-Entwicklung](#frontend-entwicklung)
9. [Tests](#tests)
10. [Beitragen zum Projekt](#beitragen-zum-projekt)

## Entwicklungsumgebung einrichten

### Voraussetzungen

- Java Development Kit (JDK) 17 oder höher
- Maven 3.6 oder höher
- Git
- IDE mit Java- und Spring-Boot-Unterstützung (empfohlen: IntelliJ IDEA, Eclipse oder VS Code)
- (Optional) Docker für Container-Entwicklung

### Schritt 1: Repository klonen

```bash
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger
```

### Schritt 2: Projekt in der IDE öffnen

Öffnen Sie das Projekt in Ihrer bevorzugten IDE. Die meisten IDEs erkennen automatisch ein Maven-Projekt.

### Schritt 3: Abhängigkeiten installieren

```bash
mvn clean install -DskipTests
```

### Schritt 4: Anwendung lokal starten

```bash
# Über Maven
mvn spring-boot:run

# Oder direkt über Java
java -jar target/logger-1.0-SNAPSHOT.jar
```

Die Anwendung ist nun unter [http://localhost:5000](http://localhost:5000) verfügbar.

### Schritt 5: Entwicklungsprofil aktivieren

Für die Entwicklung sollten Sie das Entwicklungsprofil verwenden:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Alternativ können Sie auch direkte JVM-Parameter verwenden:

```bash
java -jar target/logger-1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

## Architekturüberblick

Der ChatGPT Logger folgt dem Spring-MVC-Architekturmuster mit einer klaren Trennung der Verantwortlichkeiten:

### Dreischichtige Architektur

1. **Präsentationsschicht**: Controller, Thymeleaf-Templates, REST-API-Endpunkte
2. **Geschäftslogikschicht**: Services, die die Kernlogik der Anwendung implementieren
3. **Datenzugriffsschicht**: Repositories für den Zugriff auf die H2-Datenbank

### Komponentendiagramm

```
+-------------------+        +-------------------+        +-------------------+
|  Präsentation     |        |  Geschäftslogik   |        |  Datenzugriff     |
|                   |        |                   |        |                   |
| - WebController   |<------>| - LogService      |<------>| - LogRepository   |
| - ApiController   |        | - EntryService    |        | - EntryRepository |
| - Templates       |        | - ExportService   |        | - H2-Datenbank    |
+-------------------+        +-------------------+        +-------------------+
```

## Projektstruktur

Die Anwendung ist als Maven-Projekt organisiert mit der folgenden Paketstruktur:

```
com.chatgpt.logger/
├── config/            # Konfigurationsklassen
├── controller/        # Web- und API-Controller
│   ├── api/           # REST-API-Controller
│   └── web/           # Web-Controller für Thymeleaf
├── model/             # Domänenmodelle und Entitäten
├── repository/        # Spring Data JPA Repositories
├── service/           # Service-Klassen für Geschäftslogik
│   ├── impl/          # Implementierungen der Service-Interfaces
├── util/              # Hilfsklassen
└── WebApplication.java  # Hauptanwendungsklasse
```

### Ressourcenstruktur

```
src/main/resources/
├── application.properties         # Hauptkonfigurationsdatei
├── application-dev.properties     # Konfiguration für Entwicklung
├── application-prod.properties    # Konfiguration für Produktion
├── application-test.properties    # Konfiguration für Tests
├── templates/                     # Thymeleaf-Templates
│   ├── fragments/                 # Wiederverwendbare Template-Fragmente
│   ├── logs/                      # Templates für Protokoll-Verwaltung
│   └── index.html                 # Hauptseite
├── static/                        # Statische Ressourcen
│   ├── css/                       # CSS-Dateien
│   ├── js/                        # JavaScript-Dateien
│   └── img/                       # Bilder
└── schema.sql                     # (Optional) SQL-Schema-Definitionen
```

## Hauptkomponenten

### Controllers

#### WebController

`WebController` ist für die Web-Oberfläche zuständig und verwendet Thymeleaf für das Rendering der Ansichten.

```java
@Controller
public class WebController {
    private final LogService logService;
    
    @Autowired
    public WebController(LogService logService) {
        this.logService = logService;
    }
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("logs", logService.getAllLogs());
        return "index";
    }
    
    // Weitere Methoden für die Weboberfläche
}
```

#### LogApiController

`LogApiController` implementiert die REST-API für die Protokollverwaltung.

```java
@RestController
@RequestMapping("/api/logs")
public class LogApiController {
    private final LogService logService;
    
    @Autowired
    public LogApiController(LogService logService) {
        this.logService = logService;
    }
    
    @GetMapping
    public ResponseEntity<List<ChatLog>> getAllLogs() {
        return ResponseEntity.ok(logService.getAllLogs());
    }
    
    // Weitere API-Methoden
}
```

### Services

`LogService` ist verantwortlich für die Geschäftslogik der Protokollverwaltung.

```java
@Service
public class LogServiceImpl implements LogService {
    private final LogRepository logRepository;
    
    @Autowired
    public LogServiceImpl(LogRepository logRepository) {
        this.logRepository = logRepository;
    }
    
    @Override
    public List<ChatLog> getAllLogs() {
        return logRepository.findAll();
    }
    
    // Weitere Service-Methoden
}
```

### Repositories

Die Repositories verwenden Spring Data JPA für den Datenbankzugriff.

```java
@Repository
public interface LogRepository extends JpaRepository<ChatLog, String> {
    List<ChatLog> findByNameContainingIgnoreCase(String name);
    
    // Weitere Repository-Methoden
}
```

## Datenmodell

Das Datenmodell besteht aus den folgenden Hauptentitäten:

### ChatLog

`ChatLog` repräsentiert ein Chat-Protokoll, das mehrere Einträge enthalten kann.

```java
@Entity
@Table(name = "chat_logs")
public class ChatLog {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    private String id;
    
    private String name;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "chatLog", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ChatEntry> entries = new ArrayList<>();
    
    // Getter und Setter
}
```

### ChatEntry

`ChatEntry` repräsentiert einen einzelnen Eintrag in einem Chat-Protokoll.

```java
@Entity
@Table(name = "chat_entries")
public class ChatEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(columnDefinition = "TEXT")
    private String input;
    
    @Column(columnDefinition = "TEXT")
    private String output;
    
    @CreationTimestamp
    private LocalDateTime timestamp;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_log_id")
    private ChatLog chatLog;
    
    // Getter und Setter
}
```

## API-Entwicklung

### Neue API-Endpunkte hinzufügen

Um einen neuen API-Endpunkt hinzuzufügen, erstellen Sie eine entsprechende Methode in einem Controller:

```java
@GetMapping("/search")
public ResponseEntity<List<ChatLog>> searchLogs(@RequestParam String query) {
    return ResponseEntity.ok(logService.searchLogs(query));
}
```

### Request-Validierung

Verwenden Sie Bean Validation, um API-Anfragen zu validieren:

```java
@PostMapping
public ResponseEntity<ChatEntry> addEntry(
        @PathVariable String logId,
        @Valid @RequestBody ChatEntryRequest request) {
    // Implementierung
}

// Anfrage-DTO
public class ChatEntryRequest {
    @NotBlank(message = "Input is required")
    private String input;
    
    @NotBlank(message = "Output is required")
    private String output;
    
    // Getter und Setter
}
```

### Fehlerbehandlung

Implementieren Sie einen globalen Exception-Handler für die API:

```java
@RestControllerAdvice
public class ApiExceptionHandler {
    
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFoundException(NotFoundException ex) {
        ApiError error = new ApiError("Not Found", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    // Weitere Exception-Handler
}
```

## Datenbankzugriff

### Benutzerdefinierte Abfragen

Für komplexere Datenbankabfragen können Sie benutzerdefinierte Methoden in den Repositories definieren:

```java
@Repository
public interface ChatEntryRepository extends JpaRepository<ChatEntry, Long> {
    // Abfrage mit JPQL
    @Query("SELECT e FROM ChatEntry e WHERE e.input LIKE %:query% OR e.output LIKE %:query%")
    List<ChatEntry> searchByContent(@Param("query") String query);
    
    // Native SQL-Abfrage
    @Query(value = "SELECT * FROM chat_entries WHERE created_at > :date", nativeQuery = true)
    List<ChatEntry> findEntriesAfterDate(@Param("date") Date date);
}
```

### Transaktionen

Verwenden Sie `@Transactional` für Methoden, die mehrere Datenbank-Operationen ausführen müssen:

```java
@Service
public class LogServiceImpl implements LogService {
    
    @Transactional
    public void moveEntries(String sourceLogId, String targetLogId) {
        ChatLog sourceLog = logRepository.findById(sourceLogId)
                .orElseThrow(() -> new NotFoundException("Source log not found"));
        
        ChatLog targetLog = logRepository.findById(targetLogId)
                .orElseThrow(() -> new NotFoundException("Target log not found"));
        
        List<ChatEntry> entries = sourceLog.getEntries();
        
        for (ChatEntry entry : entries) {
            entry.setChatLog(targetLog);
            entryRepository.save(entry);
        }
        
        sourceLog.getEntries().clear();
        logRepository.save(sourceLog);
        logRepository.save(targetLog);
    }
}
```

## Frontend-Entwicklung

### Thymeleaf-Templates

Die Weboberfläche verwendet Thymeleaf für das Server-seitige Rendering:

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>ChatGPT Logger</title>
    <link rel="stylesheet" th:href="@{/css/styles.css}">
</head>
<body>
    <h1>Chat Logs</h1>
    
    <div class="log-list">
        <div class="log-item" th:each="log : ${logs}">
            <h2 th:text="${log.name}">Log Name</h2>
            <p>Created: <span th:text="${#temporals.format(log.createdAt, 'dd-MM-yyyy HH:mm')}">Date</span></p>
            <a th:href="@{'/logs/' + ${log.id}}">View Details</a>
        </div>
    </div>
    
    <script th:src="@{/js/scripts.js}"></script>
</body>
</html>
```

### JavaScript-Interaktionen

Client-seitige Interaktionen werden mit JavaScript implementiert:

```javascript
document.addEventListener('DOMContentLoaded', function() {
    // Einfache Suche
    const searchInput = document.getElementById('search-input');
    const searchButton = document.getElementById('search-button');
    
    searchButton.addEventListener('click', function() {
        const query = searchInput.value.trim();
        if (query) {
            window.location.href = `/search?q=${encodeURIComponent(query)}`;
        }
    });
    
    // AJAX-Beispiel für die API
    function loadLogData(logId) {
        fetch(`/api/logs/${logId}`)
            .then(response => response.json())
            .then(data => {
                // Daten verarbeiten
                displayLogData(data);
            })
            .catch(error => console.error('Error loading log data:', error));
    }
    
    function displayLogData(log) {
        // Log-Daten in der UI anzeigen
    }
});
```

## Tests

### Unit-Tests

Unit-Tests für Services:

```java
@ExtendWith(MockitoExtension.class)
public class LogServiceTest {
    @Mock
    private LogRepository logRepository;
    
    @InjectMocks
    private LogServiceImpl logService;
    
    @Test
    public void testGetAllLogs() {
        // Arrange
        List<ChatLog> expectedLogs = Arrays.asList(
            new ChatLog("1", "Test Log 1", LocalDateTime.now()),
            new ChatLog("2", "Test Log 2", LocalDateTime.now())
        );
        when(logRepository.findAll()).thenReturn(expectedLogs);
        
        // Act
        List<ChatLog> actualLogs = logService.getAllLogs();
        
        // Assert
        assertEquals(expectedLogs.size(), actualLogs.size());
        assertEquals(expectedLogs.get(0).getName(), actualLogs.get(0).getName());
        verify(logRepository).findAll();
    }
}
```

### Integrationstests

Integrationstests mit Spring Boot:

```java
@SpringBootTest
@AutoConfigureMockMvc
public class LogApiControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    
    @Test
    public void testGetAllLogs() throws Exception {
        mockMvc.perform(get("/api/logs"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray());
    }
}
```

### Repository-Tests

Tests für Repositories mit einer In-Memory-Datenbank:

```java
@DataJpaTest
public class LogRepositoryTest {
    @Autowired
    private LogRepository logRepository;
    
    @Test
    public void testFindByName() {
        // Arrange
        ChatLog log = new ChatLog();
        log.setName("Test Log");
        logRepository.save(log);
        
        // Act
        List<ChatLog> foundLogs = logRepository.findByNameContainingIgnoreCase("test");
        
        // Assert
        assertFalse(foundLogs.isEmpty());
        assertEquals("Test Log", foundLogs.get(0).getName());
    }
}
```

## Beitragen zum Projekt

### Workflow

1. **Fork** erstellen: Erstellen Sie einen Fork des Repositories auf GitHub
2. **Feature-Branch** erstellen: `git checkout -b feature/meine-neue-funktion`
3. **Änderungen** vornehmen und committen: `git commit -am 'Neue Funktion: XYZ'`
4. **Push** zu Ihrem Fork: `git push origin feature/meine-neue-funktion`
5. **Pull Request** erstellen von Ihrem Fork zum Haupt-Repository

### Coding-Standards

- Folgen Sie den Java-Konventionen für die Namensgebung (CamelCase)
- Verwenden Sie aussagekräftige Namen für Klassen, Methoden und Variablen
- Fügen Sie JavaDoc-Kommentare zu öffentlichen Klassen und Methoden hinzu
- Schreiben Sie Unit-Tests für neue Funktionen
- Halten Sie sich an die Architekturprinzipien des Projekts

### Pull-Request-Richtlinien

- Beschreiben Sie klar, welches Problem Ihr PR löst
- Halten Sie PRs fokussiert und vermeiden Sie zu viele Änderungen in einem PR
- Stellen Sie sicher, dass alle Tests bestanden werden
- Fügen Sie bei Bedarf Dokumentation hinzu
- Respektieren Sie das Feedback der Maintainer

### Lokale Umgebung für Tests

Vor dem Einreichen eines Pull Requests:

```bash
# Führen Sie alle Tests aus
mvn clean test

# Stellen Sie sicher, dass der Code den Checkstyle-Regeln entspricht
mvn checkstyle:check

# Führen Sie eine lokale Integration durch
mvn clean package spring-boot:run
```