# ChatGPT Logger - Migrationsanleitung

## Einführung

Diese Anleitung beschreibt den Prozess der Migration des ChatGPT Loggers zwischen verschiedenen Umgebungen oder Servern. Sie erhalten detaillierte Informationen zu den unterschiedlichen Migrationspfaden und Best Practices.

## Inhaltsverzeichnis

1. [Migrationsszenarios](#migrationsszenarios)
2. [Vorbereitung der Migration](#vorbereitung-der-migration)
3. [Datenmigration](#datenmigration)
4. [Migration auf einen anderen Server](#migration-auf-einen-anderen-server)
5. [Migration zu Docker](#migration-zu-docker)
6. [Migration zu OpenShift](#migration-zu-openshift)
7. [Migration von der Standalone- zur Web-Version](#migration-von-der-standalone--zur-web-version)
8. [Problembehebung bei der Migration](#problembehebung-bei-der-migration)

## Migrationsszenarios

Der ChatGPT Logger kann in verschiedenen Szenarien migriert werden:

1. **Servermigration**: Von einem Server zu einem anderen
2. **Plattformmigration**: Von einer einfachen JAR-Bereitstellung zu Docker oder OpenShift
3. **Versionsmigration**: Von der Standalone-Java-Anwendung zur Web-Anwendung
4. **Datenmigration**: Übertragen der Daten auf ein neues System oder eine neue Datenbank

Diese Anleitung behandelt alle diese Szenarien und bietet schrittweise Anleitungen für jeden Fall.

## Vorbereitung der Migration

Bevor Sie mit der Migration beginnen, sollten Sie folgende Vorbereitungen treffen:

### 1. Backup erstellen

Erstellen Sie immer ein vollständiges Backup Ihrer Daten:

```bash
# Stoppen Sie die Anwendung
systemctl stop chatgpt-logger
# oder
docker stop chatgpt-logger

# Sichern Sie das Datenverzeichnis
tar -czvf chatgpt-logger-backup-$(date +%Y%m%d).tar.gz /pfad/zu/data/
```

### 2. Systemanforderungen prüfen

Stellen Sie sicher, dass das Zielsystem die erforderlichen Voraussetzungen erfüllt:

- Java 17 oder höher
- Ausreichend Festplattenspeicher (mindestens 1 GB)
- Entsprechende Berechtigungen für die Installation

### 3. Aktuelle Konfiguration dokumentieren

Notieren Sie sich die aktuelle Konfiguration:

- Port-Einstellungen
- Datenbankpfade
- Benutzerdefinierte Eigenschaften in `application.properties`
- Umgebungsvariablen

## Datenmigration

Die Datenmigration ist ein zentraler Teil des Migrationsprozesses.

### H2-Datenbank migrieren

Der ChatGPT Logger verwendet standardmäßig eine H2-Datenbank. Um diese zu migrieren:

```bash
# Stoppen Sie die Anwendung auf dem Quellsystem
systemctl stop chatgpt-logger

# Kopieren Sie die Datenbankdateien
scp /pfad/zu/data/chatgpt-logger-db* benutzer@zielsystem:/ziel/pfad/zu/data/

# Stellen Sie sicher, dass die Berechtigungen korrekt sind
ssh benutzer@zielsystem "chmod 644 /ziel/pfad/zu/data/chatgpt-logger-db*"
```

### Datenbank-Kompatibilität

Wenn Sie zwischen verschiedenen Betriebssystemen migrieren, können Kompatibilitätsprobleme auftreten. In diesem Fall:

1. Exportieren Sie die Daten als JSON:
   ```bash
   curl -X GET http://quellsystem:5000/api/export > export.json
   ```

2. Importieren Sie die Daten auf dem Zielsystem:
   ```bash
   curl -X POST -H "Content-Type: application/json" -d @export.json http://zielsystem:5000/api/import
   ```

### Teilmigration

Wenn Sie nur bestimmte Chat-Protokolle migrieren möchten:

1. Exportieren Sie die ausgewählten Protokolle als JSON oder XML
2. Importieren Sie sie auf dem Zielsystem über die API oder Weboberfläche

## Migration auf einen anderen Server

### JAR-Datei-Migration

Dies ist die einfachste Migrationsmethode:

#### Schritt 1: Anwendung auf dem Quellserver erstellen

```bash
cd /pfad/zum/chatgpt-logger
mvn clean package -DskipTests
```

#### Schritt 2: Dateien auf den Zielserver übertragen

```bash
# JAR-Datei übertragen
scp target/logger-1.0-SNAPSHOT.jar benutzer@zielsystem:/ziel/verzeichnis/

# Konfigurationsdatei übertragen
scp application.properties benutzer@zielsystem:/ziel/verzeichnis/

# Daten übertragen
scp -r data benutzer@zielsystem:/ziel/verzeichnis/
```

#### Schritt 3: Startskript erstellen

Erstellen Sie auf dem Zielserver ein Startskript `run.sh`:

```bash
#!/bin/bash
java -jar logger-1.0-SNAPSHOT.jar
```

Machen Sie es ausführbar:

```bash
chmod +x /ziel/verzeichnis/run.sh
```

#### Schritt 4: Anwendung auf dem Zielserver starten

```bash
cd /ziel/verzeichnis
./run.sh
```

### Systemd-Service einrichten

Für eine dauerhafte Installation:

```bash
cat << EOF | sudo tee /etc/systemd/system/chatgpt-logger.service
[Unit]
Description=ChatGPT Logger
After=network.target

[Service]
User=benutzer
WorkingDirectory=/ziel/verzeichnis
ExecStart=/usr/bin/java -jar logger-1.0-SNAPSHOT.jar
Restart=on-failure

[Install]
WantedBy=multi-user.target
EOF

sudo systemctl daemon-reload
sudo systemctl enable chatgpt-logger
sudo systemctl start chatgpt-logger
```

## Migration zu Docker

### Vorbereitung

1. Stellen Sie sicher, dass Docker auf dem Zielserver installiert ist
2. Bereiten Sie die Quellcode-Basis vor

### Schritte

#### Schritt 1: Docker-Image bauen

```bash
# Klonen Sie das Repository (falls noch nicht geschehen)
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger

# Bauen Sie das Image
docker build -t chatgpt-logger:latest .
```

#### Schritt 2: Datenverzeichnis vorbereiten

```bash
# Erstellen Sie ein Verzeichnis für die Daten
mkdir -p /data/chatgpt-logger

# Kopieren Sie bestehende Daten (falls vorhanden)
cp -r /pfad/zur/alten/datenbank/* /data/chatgpt-logger/
```

#### Schritt 3: Docker-Container starten

```bash
docker run -d \
  --name chatgpt-logger \
  -p 5000:8080 \
  -v /data/chatgpt-logger:/opt/app-root/src/data \
  chatgpt-logger:latest
```

#### Schritt 4: Überprüfen Sie die Migration

```bash
# Überprüfen Sie, ob der Container läuft
docker ps

# Zeigen Sie die Logs an
docker logs chatgpt-logger
```

## Migration zu OpenShift

### Vorbereitung

1. OpenShift CLI (oc) installieren
2. Bei OpenShift anmelden
3. Quellcode vorbereiten

### Schritte

#### Schritt 1: Bei OpenShift anmelden

```bash
oc login <cluster-url> --token=<token>
```

#### Schritt 2: Projekt erstellen

```bash
oc new-project chatgpt-logger
```

#### Schritt 3: Dateien migrieren

Vor dem Deployment müssen Sie sicherstellen, dass Ihre Daten migriert werden:

```bash
# Erstellen Sie ein PVC für die Daten
oc apply -f openshift/pvc.yaml

# Starten Sie einen temporären Pod, um Daten zu kopieren
oc run temp-pod --image=busybox -i --rm -- sleep 3600
```

In einem anderen Terminal:

```bash
# Kopieren Sie Ihre Daten in den temporären Pod
oc cp /pfad/zu/ihrer/datenbank temp-pod:/data

# Kopieren Sie die Daten vom temporären Pod in das PVC
oc exec temp-pod -- cp -r /data/* /mnt/
```

#### Schritt 4: Deployment ausführen

```bash
# Verwenden Sie das bereitgestellte Skript
./openshift/deploy.sh
```

#### Schritt 5: Route überprüfen

```bash
oc get route chatgpt-logger -o jsonpath='{.spec.host}'
```

## Migration von der Standalone- zur Web-Version

Der ChatGPT Logger wurde ursprünglich als Standalone-Java-Anwendung mit Swing UI entwickelt und später zu einer Spring Boot-Webanwendung weiterentwickelt. Wenn Sie von der älteren Standalone-Version zur Web-Version migrieren möchten:

### Datenmigration

Die Standalone-Version speichert Protokolle als JSON-Dateien im `logs`-Verzeichnis. Die Web-Version verwendet eine H2-Datenbank.

#### Schritt 1: Daten exportieren

Verwenden Sie das Export-Tool der Standalone-Version:

```bash
java -cp chatgpt-logger-standalone.jar com.chatgpt.logger.util.ExportUtil --output logs_export.json
```

Oder kopieren Sie die JSON-Protokolldateien manuell.

#### Schritt 2: Daten importieren

1. Starten Sie die Web-Version
2. Verwenden Sie den API-Endpunkt zum Importieren:
   ```bash
   curl -X POST -H "Content-Type: application/json" -d @logs_export.json http://localhost:5000/api/import
   ```

Alternativ können Sie das Importtool verwenden:

```bash
java -jar logger-1.0-SNAPSHOT.jar --spring.profiles.active=import --import.file=logs_export.json
```

## Problembehebung bei der Migration

### Häufige Probleme und Lösungen

#### Datenbank-Inkompatibilität

**Problem**: Die H2-Datenbank ist zwischen verschiedenen Betriebssystemen oder Java-Versionen nicht kompatibel.

**Lösung**:
1. Exportieren Sie die Daten als JSON oder XML
2. Erstellen Sie eine neue, leere Datenbank auf dem Zielsystem
3. Importieren Sie die Daten

#### Berechtigungsprobleme

**Problem**: Die Anwendung kann nicht auf die Datenbankdateien zugreifen.

**Lösung**:
```bash
# Berechtigungen korrigieren
chmod -R 755 /pfad/zu/daten
chown -R benutzer:gruppe /pfad/zu/daten
```

#### Pfadprobleme

**Problem**: Die Anwendung findet die Datenbankdateien nicht am erwarteten Ort.

**Lösung**: Konfigurieren Sie den korrekten Datenbankpfad in `application.properties`:
```properties
spring.datasource.url=jdbc:h2:file:/korrekter/pfad/zu/chatgpt-logger-db
```

#### Port-Konflikte

**Problem**: Der Port 5000 ist bereits belegt.

**Lösung**: Ändern Sie den Port in `application.properties`:
```properties
server.port=8080
```

### Migration fehlgeschlagen

Wenn die Migration fehlschlägt:

1. Stellen Sie das Backup wieder her
2. Überprüfen Sie die Logs für Fehlermeldungen
3. Überprüfen Sie die Systemvoraussetzungen
4. Versuchen Sie eine schrittweise Migration (erst Daten, dann Anwendung)

### Support kontaktieren

Bei anhaltenden Problemen:
- Erstellen Sie ein Issue auf GitHub
- Kontaktieren Sie den Support unter support@lopez.codes (nur für kommerzielle Lizenzen)
- Besuchen Sie das Support-Forum