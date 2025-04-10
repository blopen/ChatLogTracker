# Beitragen zum ChatGPT Logger

Vielen Dank für Ihr Interesse am ChatGPT Logger! Dieses Dokument bietet Informationen darüber, wie Sie zu diesem Projekt beitragen können.

## Entwicklungsumgebung einrichten

1. **Voraussetzungen:**
   - Java Development Kit (JDK) 17 oder höher
   - Maven 3.6 oder höher
   - Git
   - Eine IDE (IntelliJ IDEA, Eclipse, VS Code etc.)

2. **Repository klonen:**
   ```bash
   git clone https://github.com/YOURUSERNAME/chatgpt-logger.git
   cd chatgpt-logger
   ```

3. **Abhängigkeiten installieren:**
   ```bash
   mvn clean install -DskipTests
   ```

4. **Anwendung starten:**
   ```bash
   # Über Maven
   mvn spring-boot:run

   # Oder direkt über Java
   java -jar target/logger-1.0-SNAPSHOT.jar
   ```

## Wie Sie beitragen können

1. **Issues:**
   - Prüfen Sie die vorhandenen Issues, um zu sehen, ob Ihr Problem bereits bekannt ist
   - Erstellen Sie neue Issues, um Fehler zu melden oder Funktionen vorzuschlagen

2. **Pull Requests:**
   - Forken Sie das Repository
   - Erstellen Sie einen Feature-Branch (`git checkout -b feature/meine-neue-funktion`)
   - Nehmen Sie Ihre Änderungen vor
   - Committen Sie Ihre Änderungen (`git commit -am 'Neue Funktion: XYZ'`)
   - Pushen Sie zu Ihrem Fork (`git push origin feature/meine-neue-funktion`)
   - Erstellen Sie einen Pull Request

## Coding Standards

Bitte halten Sie sich an die folgenden Standards:

- Folgen Sie den Java-Konventionen für die Namensgebung
- Verwenden Sie aussagekräftige Namen für Klassen, Methoden und Variablen
- Fügen Sie Javadoc-Kommentare zu Ihren öffentlichen Klassen und Methoden hinzu
- Schreiben Sie Unit-Tests für neue Funktionen
- Halten Sie sich an die Architektur des Projekts

## Testricht

Stellen Sie vor dem Einreichen eines Pull Requests sicher, dass:

1. Alle Tests bestehen:
   ```bash
   mvn clean test
   ```

2. Der Code den Checkstyle-Regeln entspricht:
   ```bash
   mvn checkstyle:check
   ```

## Lizenz und Attribution

Durch das Einreichen eines Pull Requests erklären Sie sich damit einverstanden, dass Ihre Beiträge unter der Lopez.codes License (LoCoL) veröffentlicht werden, die im Hauptverzeichnis des Projekts zu finden ist.

## Fragen?

Wenn Sie Fragen haben, zögern Sie nicht, ein Issue zu erstellen oder uns direkt zu kontaktieren.

Vielen Dank für Ihre Unterstützung!