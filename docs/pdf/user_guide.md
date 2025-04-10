# ChatGPT Logger - Benutzeranleitung

## Einführung

Willkommen zur Benutzeranleitung des ChatGPT Loggers! Diese Anleitung führt Sie durch die Verwendung der Anwendung und erklärt alle verfügbaren Funktionen.

## Inhaltsverzeichnis

1. [Überblick](#überblick)
2. [Erste Schritte](#erste-schritte)
3. [Die Benutzeroberfläche](#die-benutzeroberfläche)
4. [Chat-Protokolle verwalten](#chat-protokolle-verwalten)
5. [Chat-Einträge verwalten](#chat-einträge-verwalten)
6. [Suchen und Filtern](#suchen-und-filtern)
7. [Exportieren und Importieren](#exportieren-und-importieren)
8. [API-Nutzung](#api-nutzung)
9. [Tipps und Tricks](#tipps-und-tricks)
10. [Fehlerbehebung](#fehlerbehebung)

## Überblick

Der ChatGPT Logger ist eine Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen. Mit dieser Anwendung können Sie:

- Chat-Protokolle erstellen und verwalten
- Eingaben und Ausgaben von ChatGPT speichern
- Nach bestimmten Inhalten suchen
- Protokolle in verschiedene Formate exportieren
- Über eine REST API programmgesteuert auf die Daten zugreifen

## Erste Schritte

### Zugriff auf die Anwendung

Öffnen Sie einen Webbrowser und navigieren Sie zur URL der Anwendung:

- Lokale Installation: [http://localhost:5000](http://localhost:5000)
- Serverinstallation: Die URL, die Ihnen vom Administrator mitgeteilt wurde

Sie sollten die Startseite des ChatGPT Loggers sehen, die eine Liste aller vorhandenen Chat-Protokolle anzeigt.

### Navigation

Die Anwendung verfügt über eine Navigationsleiste am oberen Rand, die folgende Optionen bietet:

- **Dashboard**: Übersicht über alle Chat-Protokolle
- **Neues Protokoll**: Erstellen eines neuen Chat-Protokolls
- **Suche**: Suchen in allen Chat-Protokollen
- **API-Dokumentation**: Zugriff auf die API-Dokumentation
- **Datenbank**: Informationen zur Datenbank (nur für Administratoren)

## Die Benutzeroberfläche

### Dashboard

Das Dashboard ist die Hauptseite der Anwendung und zeigt eine Übersicht aller Chat-Protokolle. Für jedes Protokoll werden folgende Informationen angezeigt:

- **Name**: Der Name des Protokolls
- **Erstellungsdatum**: Wann das Protokoll erstellt wurde
- **Anzahl der Einträge**: Wie viele Interaktionen im Protokoll enthalten sind
- **Aktionen**: Schaltflächen zum Anzeigen, Bearbeiten oder Löschen des Protokolls

### Detailansicht

Die Detailansicht zeigt den Inhalt eines Chat-Protokolls an. Hier sehen Sie alle Eingaben und Ausgaben in chronologischer Reihenfolge. Jeder Eintrag besteht aus:

- **Zeitstempel**: Wann der Eintrag erstellt wurde
- **Eingabe**: Die Anfrage an ChatGPT
- **Ausgabe**: Die Antwort von ChatGPT
- **Aktionen**: Schaltflächen zum Bearbeiten oder Löschen des Eintrags

## Chat-Protokolle verwalten

### Neues Protokoll erstellen

Um ein neues Chat-Protokoll zu erstellen:

1. Klicken Sie auf "Neues Protokoll" in der Navigationsleiste
2. Geben Sie einen Namen für das Protokoll ein
3. Klicken Sie auf "Erstellen"

Sie werden zur Detailansicht des neuen Protokolls weitergeleitet, wo Sie nun Einträge hinzufügen können.

### Protokoll bearbeiten

Um den Namen eines Protokolls zu ändern:

1. Klicken Sie auf das Bearbeiten-Symbol (Stift) neben dem Protokoll im Dashboard
2. Geben Sie den neuen Namen ein
3. Klicken Sie auf "Speichern"

### Protokoll löschen

Um ein Protokoll zu löschen:

1. Klicken Sie auf das Löschen-Symbol (Mülleimer) neben dem Protokoll im Dashboard
2. Bestätigen Sie die Löschung im Dialog

**Hinweis**: Diese Aktion kann nicht rückgängig gemacht werden. Alle Einträge im Protokoll werden ebenfalls gelöscht.

## Chat-Einträge verwalten

### Neuen Eintrag hinzufügen

Um einen neuen Eintrag zu einem Protokoll hinzuzufügen:

1. Navigieren Sie zur Detailansicht des Protokolls
2. Scrollen Sie zum Ende der Seite
3. Geben Sie den Text der Anfrage in das Feld "Eingabe" ein
4. Geben Sie die Antwort in das Feld "Ausgabe" ein
5. Klicken Sie auf "Hinzufügen"

Der neue Eintrag wird sofort zur Liste der Einträge hinzugefügt.

### Eintrag bearbeiten

Um einen bestehenden Eintrag zu bearbeiten:

1. Klicken Sie auf das Bearbeiten-Symbol (Stift) neben dem Eintrag
2. Ändern Sie die Eingabe und/oder Ausgabe
3. Klicken Sie auf "Speichern"

### Eintrag löschen

Um einen Eintrag zu löschen:

1. Klicken Sie auf das Löschen-Symbol (Mülleimer) neben dem Eintrag
2. Bestätigen Sie die Löschung im Dialog

## Suchen und Filtern

### Volltextsuche

Um in allen Protokollen zu suchen:

1. Klicken Sie auf "Suche" in der Navigationsleiste
2. Geben Sie den Suchbegriff ein
3. Klicken Sie auf "Suchen"

Die Ergebnisse zeigen alle Einträge, deren Eingabe oder Ausgabe den Suchbegriff enthält.

### Filtern nach Datum

Um Einträge nach Datum zu filtern:

1. Verwenden Sie die Datumsfelder auf der Suchseite
2. Wählen Sie ein Start- und Enddatum aus
3. Klicken Sie auf "Filtern"

### Erweiterte Suche

Für komplexere Suchanfragen können Sie die erweiterte Suche verwenden:

1. Klicken Sie auf "Erweiterte Suche"
2. Stellen Sie die gewünschten Filter ein (Protokollname, Datum, Inhalt, etc.)
3. Klicken Sie auf "Suchen"

## Exportieren und Importieren

### Protokoll exportieren

Um ein Protokoll zu exportieren:

1. Navigieren Sie zur Detailansicht des Protokolls
2. Klicken Sie auf "Exportieren"
3. Wählen Sie das gewünschte Format (JSON, XML, CSV, PDF)
4. Klicken Sie auf "Download"

Die Datei wird auf Ihren Computer heruntergeladen.

### Mehrere Protokolle exportieren

Um mehrere Protokolle gleichzeitig zu exportieren:

1. Wählen Sie im Dashboard die zu exportierenden Protokolle aus (Checkboxen)
2. Klicken Sie auf "Ausgewählte exportieren"
3. Wählen Sie das gewünschte Format
4. Klicken Sie auf "Download"

### Protokoll importieren

Um ein Protokoll zu importieren:

1. Klicken Sie im Dashboard auf "Importieren"
2. Wählen Sie die zu importierende Datei aus (JSON oder XML)
3. Klicken Sie auf "Hochladen"
4. Überprüfen Sie die importierten Daten und klicken Sie auf "Bestätigen"

## API-Nutzung

Der ChatGPT Logger bietet eine REST API für die programmatische Nutzung.

### API-Dokumentation

Die vollständige API-Dokumentation finden Sie unter:

- Lokal: [http://localhost:5000/swagger-ui.html](http://localhost:5000/swagger-ui.html)
- Server: Ihre-Server-URL/swagger-ui.html

### Basis-URL

Die Basis-URL für alle API-Anfragen ist:

```
http://localhost:5000/api
```

### Authentifizierung

Derzeit erfordert die API keine Authentifizierung. In zukünftigen Versionen wird eine Authentifizierung implementiert.

### Häufig verwendete Endpunkte

#### Alle Protokolle abrufen

```
GET /api/logs
```

#### Neues Protokoll erstellen

```
POST /api/logs?name=Mein%20Protokoll
```

#### Protokoll abrufen

```
GET /api/logs/{logId}
```

#### Eintrag hinzufügen

```
POST /api/logs/{logId}/entries
```

Mit dem folgenden JSON-Body:
```json
{
  "input": "Meine Frage an ChatGPT",
  "output": "Die Antwort von ChatGPT"
}
```

## Tipps und Tricks

### Tastenkombinationen

- **Strg+N**: Neues Protokoll erstellen
- **Strg+S**: Aktuelles Formular speichern
- **Strg+F**: Suche öffnen
- **Esc**: Dialog schließen

### Protokolle organisieren

Verwenden Sie ein konsistentes Benennungsschema für Ihre Protokolle, z.B.:

- YYYY-MM-DD - Thema
- Projekt - Thema
- Kunde - Projekt - Thema

### Große Protokolle

Bei sehr großen Protokollen mit vielen Einträgen:

- Teilen Sie die Protokolle in kleinere, thematisch zusammenhängende Protokolle auf
- Verwenden Sie die Exportfunktion, um ältere Protokolle zu sichern und aus der aktiven Datenbank zu entfernen
- Nutzen Sie die Suchfunktion, um spezifische Informationen zu finden

## Fehlerbehebung

### Häufige Probleme

#### Seite lädt nicht

- Überprüfen Sie Ihre Internetverbindung
- Stellen Sie sicher, dass die URL korrekt ist
- Prüfen Sie, ob der Server läuft

#### Änderungen werden nicht gespeichert

- Überprüfen Sie, ob Sie die Speichern-Schaltfläche geklickt haben
- Löschen Sie den Browser-Cache und versuchen Sie es erneut
- Prüfen Sie, ob die Datenbank schreibgeschützt ist

#### Export funktioniert nicht

- Stellen Sie sicher, dass Sie die richtige Export-Option gewählt haben
- Überprüfen Sie, ob Ihr Browser Downloads blockiert
- Versuchen Sie ein anderes Exportformat

### Support kontaktieren

Wenn Sie weitere Hilfe benötigen, kontaktieren Sie uns:

- Erstellen Sie ein Issue auf GitHub
- Senden Sie eine E-Mail an support@lopez.codes (nur bei kommerzieller Nutzung)
- Besuchen Sie das Support-Forum unter [forum.lopez.codes](https://forum.lopez.codes)