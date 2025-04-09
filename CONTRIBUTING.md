# Beitrag zum ChatGPT Logger

Vielen Dank für Ihr Interesse, zum ChatGPT Logger beizutragen! Dieses Dokument enthält Richtlinien für Beiträge zum Projekt.

## Code of Conduct

Bitte seien Sie respektvoll zu anderen Mitwirkenden und Nutzern. Wir möchten eine positive und einladende Gemeinschaft schaffen.

## Wie kann ich beitragen?

Es gibt viele Möglichkeiten, wie Sie zu diesem Projekt beitragen können:

### Fehler melden

- Prüfen Sie, ob der Fehler bereits gemeldet wurde
- Verwenden Sie die Issue-Vorlage, um einen neuen Fehler zu melden
- Beschreiben Sie die Schritte zur Reproduktion des Fehlers
- Fügen Sie Screenshots hinzu, wenn möglich

### Funktionen vorschlagen

- Prüfen Sie, ob die Funktion bereits vorgeschlagen wurde
- Beschreiben Sie das erwartete Verhalten
- Erklären Sie, warum diese Funktion nützlich wäre

### Code beisteuern

1. Forken Sie das Repository
2. Erstellen Sie einen Feature-Branch (`git checkout -b feature/meine-neue-funktion`)
3. Nehmen Sie Ihre Änderungen vor
4. Führen Sie Tests durch, um sicherzustellen, dass alles funktioniert
5. Committen Sie Ihre Änderungen (`git commit -m 'Füge meine neue Funktion hinzu'`)
6. Pushen Sie in den Branch (`git push origin feature/meine-neue-funktion`)
7. Erstellen Sie einen Pull Request

## Entwicklungsumgebung einrichten

```bash
# Repository klonen
git clone https://github.com/ihrbenutzer/chatgpt-logger.git
cd chatgpt-logger

# Abhängigkeiten installieren und bauen
mvn clean install
```

## Projektstruktur

- `src/main/java/com/chatgpt/logger/web/` - Web-Anwendung
- `src/main/java/com/chatgpt/logger/util/` - Hilfsfunktionen
- `src/main/resources/` - Konfigurationsdateien und Templates
- `src/test/` - Testklassen

## Coding-Richtlinien

- Folgen Sie den Java-Konventionen für Namensgebung
- Schreiben Sie Javadoc-Kommentare für öffentliche Methoden
- Fügen Sie Tests für neue Funktionen hinzu
- Halten Sie die Methoden klein und fokussiert

## Pull-Request-Prozess

1. Aktualisieren Sie die README.md mit Details zu Änderungen, falls erforderlich
2. Aktualisieren Sie bei Bedarf die Versionsnummer in `pom.xml`
3. Der Pull Request wird nach der Überprüfung durch mindestens einen Projektbetreuer zusammengeführt

## Lizenz

Dieses Projekt steht unter der Lopez.codes Lizenz (LoCoL). Alle Beiträge werden unter derselben Lizenz veröffentlicht. Beachten Sie, dass die Lizenz die Namensnennung von Lopez.codes als ursprünglichen Beitragenden erfordert.