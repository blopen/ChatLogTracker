

# ChatGPT Logger

Eine professionelle Java-Anwendung zum Protokollieren und Verwalten von ChatGPT-Interaktionen.

![ChatGPT Logger](docs/images/logo.png)

## Übersicht

Der ChatGPT Logger ist eine umfassende Lösung zur Protokollierung, Archivierung und Analyse von ChatGPT-Kommunikation. Die Anwendung ermöglicht es Benutzern, sämtliche Eingaben und Ausgaben zu speichern, zu durchsuchen und zu exportieren.

Entwickelt als Spring Boot-Webanwendung, bietet der Logger eine benutzerfreundliche Oberfläche sowie eine umfangreiche REST-API für die Integration in bestehende Systeme.

## Hauptfunktionen

- **Chat-Protokollierung**: Speichern Sie sämtliche Eingaben und Antworten von ChatGPT
- **Protokollverwaltung**: Erstellen, bearbeiten und organisieren Sie verschiedene Protokolle
- **Volltextsuche**: Durchsuchen Sie alle gespeicherten Interaktionen nach Schlüsselwörtern
- **Exportfunktionen**: Exportieren Sie Protokolle in verschiedenen Formaten (JSON, XML, CSV, PDF)
- **REST-API**: Programmgesteuerte Integration mit anderen Anwendungen
- **Web-Interface**: Benutzerfreundliche Weboberfläche für einfachen Zugriff
- **Berechtigungssystem**: Differenzierte Zugriffskontrolle für Teams

## Screenshot

![Screenshot](docs/images/screenshot.png)

## Installation

Detaillierte Installationsanweisungen finden Sie in der [Installationsanleitung](docs/pdf/installation_guide.md).

### Schnellstart

```bash
# JAR-Datei herunterladen
wget https://github.com/yourusername/chatgpt-logger/releases/download/v1.0.0/logger-1.0.0.jar

# Anwendung starten
java -jar logger-1.0.0.jar
```

Öffnen Sie Ihren Browser und navigieren Sie zu [http://localhost:5000](http://localhost:5000)

## Dokumentation

Die vollständige Dokumentation finden Sie im [docs](docs) Verzeichnis:

- [Benutzerhandbuch](docs/pdf/user_guide.md)
- [API-Dokumentation](docs/pdf/api_documentation.md)
- [Entwickleranleitung](docs/pdf/development_guide.md)
- [Deployment-Anleitung](docs/pdf/deployment_guide.md)

Alle Dokumentationen sind zusätzlich als HTML-Dateien im Verzeichnis [docs/pdf/html](docs/pdf/html) verfügbar.

## Entwicklung

### Voraussetzungen

- Java Development Kit (JDK) 17 oder höher
- Maven 3.6 oder höher
- Git

### Einrichtung der Entwicklungsumgebung

```bash
# Repository klonen
git clone https://github.com/yourusername/chatgpt-logger.git
cd chatgpt-logger

# Abhängigkeiten installieren
mvn clean install -DskipTests

# Anwendung starten
mvn spring-boot:run
```

Weitere Informationen finden Sie in der [Entwickleranleitung](docs/pdf/development_guide.md).

## Beitragen

Wir freuen uns über Beiträge! Bitte lesen Sie [CONTRIBUTING.md](CONTRIBUTING.md) für Details zum Einreichen von Pull Requests.

## Deployment

Der ChatGPT Logger unterstützt verschiedene Deployment-Szenarien:

- Eigenständige JAR-Anwendung
- Docker-Container
- OpenShift/Kubernetes
- Tomcat-Server

Details finden Sie in der [Deployment-Anleitung](docs/pdf/deployment_guide.md).

## Lizenz

Dieses Projekt ist unter der Lopez.codes License (LoCoL) lizenziert - siehe [LICENSE](LICENSE) für Details. Die Lizenz ermöglicht die kostenlose Nutzung für private und nicht-kommerzielle Zwecke. Für die kommerzielle Nutzung in Organisationen mit mehr als 5 Mitarbeitern ist eine Lizenz erforderlich.

## Kontakt

- **Website**: [lopez.codes](https://lopez.codes)
- **Forum**: [forum.lopez.codes](https://forum.lopez.codes)
- **E-Mail**: support@lopez.codes (nur bei kommerzieller Nutzung)
