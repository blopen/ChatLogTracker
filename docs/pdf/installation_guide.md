# ChatGPT Logger - Installationsanleitung

## Einführung

Diese Anleitung beschreibt die verschiedenen Möglichkeiten zur Installation und Einrichtung des ChatGPT Loggers. Sie erhalten schrittweise Anleitungen für verschiedene Installationsmethoden und Umgebungen.

## Inhaltsverzeichnis

1. [Voraussetzungen](#voraussetzungen)
2. [Installation als JAR-Anwendung](#installation-als-jar-anwendung)
3. [Installation mit Docker](#installation-mit-docker)
4. [Installation auf OpenShift](#installation-auf-openshift)
5. [Installation auf Tomcat-Server](#installation-auf-tomcat-server)
6. [Konfiguration nach der Installation](#konfiguration-nach-der-installation)
7. [Überprüfung der Installation](#überprüfung-der-installation)
8. [Fehlerbehebung](#fehlerbehebung)

## Voraussetzungen

Bevor Sie mit der Installation beginnen, stellen Sie sicher, dass Ihr System die folgenden Voraussetzungen erfüllt:

### Allgemeine Voraussetzungen

- Java 17 oder höher
- Mindestens 512 MB RAM (empfohlen: 1 GB)
- Mindestens 200 MB freier Festplattenspeicher (zusätzlicher Speicher für Daten)
- Internetverbindung für den Zugriff auf Maven-Repositories (nur für Build)

### Spezifische Voraussetzungen je nach Installationsmethode

- **Docker-Installation**: Docker Engine 20.10 oder höher
- **OpenShift-Installation**: OpenShift-Cluster-Zugang mit entsprechenden Berechtigungen
- **Tomcat-Installation**: Tomcat 9 oder höher

## Installation als JAR-Anwendung

Dies ist die einfachste Methode, um den ChatGPT Logger lokal oder auf einem Server zu installieren.

### Schritt 1: JAR-Datei herunterladen

Laden Sie die neueste Version der JAR-Datei von der Release-Seite herunter:

```bash
wget https://github.com/yourusername/chatgpt-logger/releases/download/v1.0.0/logger-1.0.0.jar -O chatgpt-logger.jar
```

Alternativ können Sie das Repository klonen und die Anwendung selbst bauen:

```bash
# Repository klonen
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger

# Mit Maven bauen
mvn clean package -DskipTests

# JAR-Datei befindet sich nun in target/logger-1.0.0.jar
```

### Schritt 2: Anwendung starten

```bash
java -jar chatgpt-logger.jar
```

Um die Anwendung mit einem benutzerdefinierten Profil oder Konfiguration zu starten:

```bash
java -jar chatgpt-logger.jar --spring.profiles.active=prod --server.port=8080
```

### Schritt 3: Als Systemdienst einrichten (optional)

Für Ubuntu/Debian-basierte Systeme:

1. Erstellen Sie eine Servicedatei:

```bash
sudo nano /etc/systemd/system/chatgpt-logger.service
```

2. Fügen Sie den folgenden Inhalt ein:

```
[Unit]
Description=ChatGPT Logger
After=network.target

[Service]
User=yourusername
WorkingDirectory=/opt/chatgpt-logger
ExecStart=/usr/bin/java -jar chatgpt-logger.jar
Restart=on-failure

[Install]
WantedBy=multi-user.target
```

3. Aktivieren und starten Sie den Dienst:

```bash
sudo systemctl daemon-reload
sudo systemctl enable chatgpt-logger
sudo systemctl start chatgpt-logger
```

## Installation mit Docker

Die Docker-Installation bietet eine isolierte und konsistente Umgebung für die Anwendung.

### Schritt 1: Docker-Image bauen oder herunterladen

**Option 1**: Verwenden Sie das vorgefertigte Image (empfohlen):

```bash
docker pull yourusername/chatgpt-logger:latest
```

**Option 2**: Image selbst bauen:

```bash
# Repository klonen (falls noch nicht geschehen)
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger

# Docker-Image bauen
docker build -t chatgpt-logger:latest .
```

### Schritt 2: Container starten

```bash
docker run -d \
  --name chatgpt-logger \
  -p 5000:8080 \
  -v /path/to/data:/opt/app-root/src/data \
  yourusername/chatgpt-logger:latest
```

Anpassungen:
- `-p 5000:8080`: Ändert den externen Port nach Bedarf
- `-v /path/to/data:/opt/app-root/src/data`: Pfad für persistente Daten

### Schritt 3: Container-Status prüfen

```bash
docker ps | grep chatgpt-logger
docker logs chatgpt-logger
```

### Schritt 4: Mit Docker Compose (optional)

Erstellen Sie eine `docker-compose.yml`-Datei:

```yaml
version: '3.8'

services:
  chatgpt-logger:
    image: yourusername/chatgpt-logger:latest
    container_name: chatgpt-logger
    ports:
      - "5000:8080"
    volumes:
      - ./data:/opt/app-root/src/data
    environment:
      - SPRING_PROFILES_ACTIVE=prod
    restart: unless-stopped
```

Starten Sie die Anwendung mit Docker Compose:

```bash
docker-compose up -d
```

## Installation auf OpenShift

Der ChatGPT Logger kann auf OpenShift-Clustern bereitgestellt werden, was eine hochverfügbare und skalierbare Lösung bietet.

### Schritt 1: OpenShift CLI einrichten

Installieren Sie die OpenShift CLI (`oc`) und melden Sie sich beim Cluster an:

```bash
oc login <cluster-url> --token=<token>
```

### Schritt 2: Projekt erstellen oder auswählen

```bash
oc new-project chatgpt-logger
# oder
oc project existing-project
```

### Schritt 3: OpenShift-Ressourcen bereitstellen

Verwenden Sie die mitgelieferten YAML-Dateien oder das Deployment-Skript:

```bash
# Mit Skript
./openshift/deploy.sh

# oder manuell
oc apply -f openshift/deployment.yaml
oc apply -f openshift/service.yaml
oc apply -f openshift/route.yaml
oc apply -f openshift/configmap.yaml
oc apply -f openshift/pvc.yaml
```

### Schritt 4: Überprüfung der Bereitstellung

```bash
oc get pods
oc get routes
```

Die Anwendung ist nun unter der generierten Route verfügbar.

## Installation auf Tomcat-Server

Für Umgebungen, die bereits Tomcat verwenden, kann der ChatGPT Logger als WAR-Datei bereitgestellt werden.

### Schritt 1: WAR-Datei erstellen

```bash
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger
mvn clean package -P tomcat
```

Die WAR-Datei befindet sich nun in `target/chatgpt-logger.war`.

### Schritt 2: WAR-Datei in Tomcat bereitstellen

Kopieren Sie die WAR-Datei in das Tomcat-Webapps-Verzeichnis:

```bash
cp target/chatgpt-logger.war /path/to/tomcat/webapps/
```

Oder verwenden Sie die Tomcat Manager-Anwendung, um die WAR-Datei hochzuladen.

### Schritt 3: Anwendungskonfiguration 

Erstellen Sie eine Datei `chatgpt-logger.properties` im Tomcat-Konfigurationsverzeichnis:

```bash
nano /path/to/tomcat/conf/chatgpt-logger.properties
```

Fügen Sie die notwendigen Konfigurationsparameter hinzu:

```properties
spring.datasource.url=jdbc:h2:file:/path/to/data/chatgpt-logger-db
spring.datasource.username=sa
spring.datasource.password=password
```

## Konfiguration nach der Installation

Nach der Installation sollten Sie grundlegende Konfigurationseinstellungen anpassen.

### Konfigurationsdatei erstellen

Erstellen Sie eine `application.properties`-Datei im gleichen Verzeichnis wie die JAR-Datei oder an einem externen Pfad, der beim Start angegeben wird:

```properties
# Grundlegende Einstellungen
server.port=5000
spring.application.name=ChatGPT Logger

# Datenbankeinstellungen
spring.datasource.url=jdbc:h2:file:./data/chatgpt-logger-db
spring.datasource.username=sa
spring.datasource.password=secure_password
spring.jpa.hibernate.ddl-auto=update

# Logging
logging.file.name=logs/chatgpt-logger.log
logging.level.com.chatgpt.logger=INFO
```

### Anwendung mit der benutzerdefinierten Konfiguration starten

```bash
java -jar chatgpt-logger.jar --spring.config.location=file:/path/to/application.properties
```

## Überprüfung der Installation

Nach erfolgreicher Installation sollten Sie die folgenden Überprüfungen durchführen:

### 1. Web-Oberfläche prüfen

Öffnen Sie einen Browser und navigieren Sie zur Anwendungs-URL:

- Lokale Installation: [http://localhost:5000](http://localhost:5000)
- Docker oder OpenShift: Die entsprechende URL oder IP-Adresse mit Port

### 2. Protokolldateien überprüfen

Prüfen Sie die Protokolldateien auf Fehler oder Warnungen:

```bash
tail -f logs/chatgpt-logger.log
```

### 3. Datenbankverbindung testen

Prüfen Sie, ob die H2-Konsole erreichbar ist (falls aktiviert):

```
http://localhost:5000/h2-console
```

Verbindungsdaten:
- JDBC URL: `jdbc:h2:file:./data/chatgpt-logger-db`
- Benutzername: `sa`
- Passwort: (Ihr Passwort)

### 4. API-Endpunkte testen

Testen Sie die Grundfunktionalität der API:

```bash
curl http://localhost:5000/api/logs
```

## Fehlerbehebung

### Häufige Probleme und Lösungen

#### Anwendung startet nicht

**Problem**: Die Anwendung startet nicht, und es wird eine Fehlermeldung angezeigt.

**Lösungen**:
1. Prüfen Sie, ob Java korrekt installiert ist: `java -version`
2. Überprüfen Sie die Protokolldateien: `tail -f logs/chatgpt-logger.log`
3. Stellen Sie sicher, dass der ausgewählte Port verfügbar ist: `netstat -tulpn | grep 5000`
4. Überprüfen Sie die Berechtigungen für die Datenbankdateien: `ls -la data/`

#### Datenbankfehler

**Problem**: Die Anwendung kann nicht auf die Datenbank zugreifen.

**Lösungen**:
1. Prüfen Sie, ob der Datenbankpfad korrekt ist
2. Stellen Sie sicher, dass ausreichende Lese-/Schreibberechtigungen vorhanden sind
3. Überprüfen Sie, ob das Datenverzeichnis existiert und erstellen Sie es bei Bedarf

#### Docker-Probleme

**Problem**: Der Docker-Container startet nicht oder ist nicht erreichbar.

**Lösungen**:
1. Überprüfen Sie die Container-Logs: `docker logs chatgpt-logger`
2. Stellen Sie sicher, dass der Port weitergeleitet wird: `docker ps`
3. Überprüfen Sie, ob das Volume korrekt gemountet ist: `docker inspect chatgpt-logger`

#### OpenShift-Probleme

**Problem**: Die Anwendung wird auf OpenShift nicht korrekt bereitgestellt.

**Lösungen**:
1. Überprüfen Sie den Pod-Status: `oc get pods`
2. Schauen Sie in die Pod-Logs: `oc logs <pod-name>`
3. Überprüfen Sie die Route-Konfiguration: `oc get route chatgpt-logger -o yaml`
4. Stellen Sie sicher, dass das PVC korrekt gebunden ist: `oc get pvc`

### Support kontaktieren

Wenn Sie weiterhin Probleme haben, kontaktieren Sie uns:

- Erstellen Sie ein Issue auf GitHub
- Senden Sie eine E-Mail an support@lopez.codes (nur bei kommerzieller Nutzung)
- Besuchen Sie das Support-Forum unter [forum.lopez.codes](https://forum.lopez.codes)