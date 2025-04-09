# ChatGPT Logger

Eine Open-Source-Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen.

[![License: Lopez.codes](https://img.shields.io/badge/License-Lopez.codes-blue.svg)](LICENSE)

## Funktionen

- Web-basierte Benutzeroberfläche für die Verwaltung von Chat-Protokollen
- Persistente Datenspeicherung in einer H2-Datenbank
- REST API für programmatischen Zugriff
- Erstellung, Bearbeitung und Löschung von Chat-Protokollen
- Anzeige aller Interaktionen in einem übersichtlichen Format
- Deployment-fähig auf Red Hat OpenShift

## Technologien

- Java 17+
- Spring Boot 2.7.x
- Spring Data JPA für Datenbankzugriff
- H2 Datenbank für Datenspeicherung
- Thymeleaf für Server-seitige HTML-Templates
- Bootstrap 5 für das Frontend-Design
- Maven für Build-Management

## Lokales Starten

### Voraussetzungen

- Java 17 JDK oder höher
- Maven 3.6 oder höher

### Schritte zum Ausführen

1. Clone das Repository
2. Navigiere zum Projektverzeichnis
3. Führe folgenden Befehl aus:

```bash
mvn clean package
java -jar target/logger-1.0-SNAPSHOT.jar
```

Alternativ mit dem bereitgestellten Skript:

```bash
./run.sh
```

Die Anwendung ist dann unter [http://localhost:5000](http://localhost:5000) verfügbar.

## Zugriff auf die Datenbank

Die H2 Datenbank-Konsole ist unter [http://localhost:5000/h2-console](http://localhost:5000/h2-console) verfügbar.

Verbindungsinformationen:
- JDBC URL: `jdbc:h2:file:./data/chatgpt-logger-db`
- Benutzername: `sa`
- Passwort: `password`

## Deployment auf OpenShift

Die Anwendung kann einfach auf einem Red Hat OpenShift-Cluster bereitgestellt werden. Folgen Sie diesen Schritten:

1. Melden Sie sich bei Ihrem OpenShift-Cluster an:
   ```bash
   oc login <cluster-url> --token=<token>
   ```

2. Führen Sie das Deployment-Skript aus:
   ```bash
   ./openshift/deploy.sh
   ```

3. Prüfen Sie den Status des Deployments:
   ```bash
   oc get pods -l app=chatgpt-logger -w
   ```

4. Rufen Sie die URL für den Zugriff auf die Anwendung ab:
   ```bash
   oc get route chatgpt-logger -o jsonpath='{.spec.host}'
   ```

Detaillierte Anweisungen finden Sie in der [OpenShift Deployment-Dokumentation](openshift/README.md).

## Migration auf einen anderen Server

Wenn Sie die Anwendung auf einen anderen Server migrieren möchten, folgen Sie unserer detaillierten [Migrationsanleitung](MIGRATION.md).

## Beitragen zum Projekt

Wir freuen uns über Beiträge zum Projekt! Bitte lesen Sie unsere [Beitragsrichtlinien](CONTRIBUTING.md) für weitere Informationen.

## Lizenz

Dieses Projekt steht unter der [Lopez.codes Lizenz](LICENSE). Diese Lizenz erfordert die Namensnennung von Lopez.codes bei Verwendung, Modifikation oder Deployment der Software.

## Projektstruktur

```
.
├── data/                  # Datenbank-Dateien
├── logs/                  # Legacy-Logdateien (JSON)
├── openshift/             # OpenShift Deployment-Konfigurationen
├── src/
│   └── main/
│       ├── java/com/chatgpt/logger/
│       │   ├── web/                       # Web-Anwendung
│       │   │   ├── WebApplication.java    # Hauptklasse
│       │   │   ├── config/                # Konfigurationen
│       │   │   ├── controller/            # Controller für Web und REST
│       │   │   ├── entity/                # JPA-Entitäten
│       │   │   ├── model/                 # Datenmodelle
│       │   │   ├── repository/            # JPA-Repositories
│       │   │   └── service/               # Geschäftslogik
│       │   └── ...                        # Standalone-Anwendung (legacy)
│       └── resources/
│           ├── application.properties     # Anwendungskonfiguration
│           ├── static/                    # Statische Ressourcen (CSS, JS)
│           └── templates/                 # Thymeleaf-Templates
├── Dockerfile             # Container-Konfiguration
├── LICENSE                # Lopez.codes Lizenz
├── CONTRIBUTING.md        # Richtlinien für Beiträge
├── MIGRATION.md           # Anleitung zur Migration
├── pom.xml                # Maven-Projektkonfiguration
└── run.sh                 # Ausführungsskript
```