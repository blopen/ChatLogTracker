# Migration der ChatGPT Logger-Anwendung

Diese Anleitung beschreibt, wie Sie Ihre ChatGPT Logger-Anwendung auf einen anderen Server migrieren können.

## Voraussetzungen für den Zielserver

- Java 17 oder höher
- Maven (optional, wenn Sie direkt das JAR-File übertragen)
- Mindestens 512 MB RAM
- 1 GB freier Festplattenspeicher

## Option 1: Einfache JAR-Datei-Migration

Diese Methode ist am einfachsten, wenn Sie die Anwendung auf einem einfachen Server ohne Container-Technologie bereitstellen möchten.

### Schritt 1: JAR-Datei erstellen
```bash
# Auf dem Quellserver
mvn clean package -DskipTests
```

### Schritt 2: Daten sichern
```bash
# Sichern der Datenbank und Logs
cp -r data backup_data
cp -r logs backup_logs
```

### Schritt 3: Dateien auf den Zielserver übertragen
```bash
# Mit SCP übertragen (ersetzen Sie USERNAME und SERVER_IP)
scp target/logger-1.0-SNAPSHOT.jar USERNAME@SERVER_IP:/ziel/verzeichnis/
scp -r backup_data USERNAME@SERVER_IP:/ziel/verzeichnis/data
scp -r backup_logs USERNAME@SERVER_IP:/ziel/verzeichnis/logs
scp run.sh USERNAME@SERVER_IP:/ziel/verzeichnis/
```

### Schritt 4: Auf dem Zielserver starten
```bash
# Auf dem Zielserver
cd /ziel/verzeichnis
chmod +x run.sh
./run.sh
```

Die Anwendung ist nun unter http://SERVER_IP:5000 erreichbar.

## Option 2: Docker-Container-Migration

Diese Methode eignet sich, wenn Sie Docker auf dem Zielserver verfügbar haben.

### Schritt 1: Docker-Image erstellen
```bash
# Auf dem Quellserver
mvn clean package -DskipTests
docker build -t chatgpt-logger:latest .
```

### Schritt 2: Docker-Image speichern und übertragen
```bash
# Image als Tar-Datei speichern
docker save chatgpt-logger:latest > chatgpt-logger.tar

# Mit SCP übertragen
scp chatgpt-logger.tar USERNAME@SERVER_IP:/ziel/verzeichnis/
```

### Schritt 3: Daten sichern (wie in Option 1)

### Schritt 4: Auf dem Zielserver starten
```bash
# Auf dem Zielserver
cd /ziel/verzeichnis
docker load < chatgpt-logger.tar
docker run -d -p 5000:8080 -v $(pwd)/data:/opt/app-root/src/data --name chatgpt-logger chatgpt-logger:latest
```

Die Anwendung ist nun unter http://SERVER_IP:5000 erreichbar.

## Option 3: Migration zu einem Standard-Tomcat-Server

Wenn Sie einen vorhandenen Tomcat-Server verwenden möchten:

### Schritt 1: WAR-Datei erstellen
Ändern Sie die Verpackung in `pom.xml` von `jar` zu `war`:

```xml
<packaging>war</packaging>
```

Dann erstellen Sie die WAR-Datei:
```bash
mvn clean package -DskipTests
```

### Schritt 2: Deployment auf Tomcat
```bash
# Kopieren in den Tomcat webapps-Ordner
scp target/logger-1.0-SNAPSHOT.war USERNAME@SERVER_IP:/pfad/zu/tomcat/webapps/chatgptlogger.war
```

### Schritt 3: Konfigurieren Sie den Datenbankpfad
Stellen Sie sicher, dass Sie in der `application.properties` den korrekten Datenbankpfad angeben:

```properties
spring.datasource.url=jdbc:h2:file:/absoluter/pfad/zu/ihrer/datenbank/chatgpt-logger-db
```

Die Anwendung ist nun unter http://SERVER_IP:8080/chatgptlogger erreichbar.

## Hinweise zur Datenmigration

- Die H2-Datenbank besteht aus mehreren Dateien im `data`-Verzeichnis.
- Stellen Sie sicher, dass alle `.db` Dateien übertragen werden.
- Wenn Sie zwischen verschiedenen Betriebssystemen migrieren, kann es zu Kompatibilitätsproblemen kommen. In diesem Fall:
  1. Exportieren Sie die Daten auf dem Quellsystem als JSON oder CSV
  2. Starten Sie die Anwendung auf dem Zielsystem mit einer leeren Datenbank
  3. Importieren Sie die Daten über die API oder das Webinterface

## Porteinstellungen ändern

Wenn Sie den Port ändern möchten, können Sie dies in der `application.properties` tun:

```properties
server.port=8080  # Ändern Sie auf den gewünschten Port
```

Oder beim Start als Parameter übergeben:

```bash
java -jar -Dserver.port=8080 logger-1.0-SNAPSHOT.jar
```