# ChatGPT Logger - API-Dokumentation

## Einführung

Diese Dokumentation beschreibt die REST-API des ChatGPT Loggers. Die API ermöglicht die programmatische Interaktion mit der Anwendung, das Verwalten von Chat-Protokollen und -Einträgen sowie das Exportieren und Importieren von Daten.

## Inhaltsverzeichnis

1. [API-Überblick](#api-überblick)
2. [Authentifizierung](#authentifizierung)
3. [Chat-Protokoll-Endpunkte](#chat-protokoll-endpunkte)
4. [Chat-Eintrags-Endpunkte](#chat-eintrags-endpunkte)
5. [Export/Import-Endpunkte](#exportimport-endpunkte)
6. [Statistik-Endpunkte](#statistik-endpunkte)
7. [Fehlerbehandlung](#fehlerbehandlung)
8. [Beispiele](#beispiele)
9. [OpenAPI/Swagger](#openapiswagger)
10. [Versionierung und Kompatibilität](#versionierung-und-kompatibilität)

## API-Überblick

Die API ist REST-basiert und verwendet JSON als primäres Datenformat. Alle Endpunkte befinden sich unter dem Basis-Pfad `/api`.

### Basis-URL

```
http://server:5000/api
```

### Unterstützte Datenformate

- JSON (primär, Content-Type: `application/json`)
- XML (optional, Content-Type: `application/xml`)

### HTTP-Methoden

Die API verwendet die folgenden HTTP-Methoden:

- `GET`: Abrufen von Ressourcen
- `POST`: Erstellen neuer Ressourcen
- `PUT`: Aktualisieren vorhandener Ressourcen
- `DELETE`: Löschen von Ressourcen

## Authentifizierung

Aktuell erfordert die API keine Authentifizierung. In zukünftigen Versionen wird eine Authentifizierung implementiert werden.

### Zukünftige Authentifizierungsmethoden

Die folgenden Authentifizierungsmethoden sind für zukünftige Versionen geplant:

1. **API-Schlüssel**
   ```
   GET /api/logs
   X-API-Key: your-api-key
   ```

2. **Bearer-Token (OAuth 2.0)**
   ```
   GET /api/logs
   Authorization: Bearer your-oauth-token
   ```

## Chat-Protokoll-Endpunkte

Diese Endpunkte dienen zur Verwaltung von Chat-Protokollen.

### Alle Protokolle abrufen

Ruft alle verfügbaren Chat-Protokolle ab.

```
GET /api/logs
```

**Parameter**:
- `page` (optional): Seitennummer für Paginierung (Standard: 0)
- `size` (optional): Anzahl der Einträge pro Seite (Standard: 20)
- `sort` (optional): Sortierfeld und -richtung (z.B. `createdAt,desc`)

**Erfolgsantwort** (200 OK):
```json
{
  "content": [
    {
      "id": "be8584b2-86d5-4727-98e4-69ac021bba12",
      "name": "Beispiel-Chat",
      "createdAt": "2025-01-15T10:30:45",
      "entryCount": 5
    },
    {
      "id": "2d234327-9c9f-47ab-9e8c-16a03f0ba18e",
      "name": "Support-Anfrage",
      "createdAt": "2025-01-16T14:22:10",
      "entryCount": 3
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "totalElements": 2,
    "totalPages": 1
  }
}
```

### Protokoll erstellen

Erstellt ein neues Chat-Protokoll.

```
POST /api/logs
```

**Parameter**:
- `name` (optional): Name des Protokolls

**Erfolgsantwort** (201 Created):
```json
{
  "id": "4cbd96c6-4b62-40b9-b423-c3a53601b052",
  "name": "Neues Protokoll",
  "createdAt": "2025-01-17T09:45:30",
  "entryCount": 0
}
```

### Protokoll abrufen

Ruft ein bestimmtes Chat-Protokoll anhand seiner ID ab.

```
GET /api/logs/{logId}
```

**Parameter**:
- `logId`: ID des abzurufenden Protokolls

**Erfolgsantwort** (200 OK):
```json
{
  "id": "be8584b2-86d5-4727-98e4-69ac021bba12",
  "name": "Beispiel-Chat",
  "createdAt": "2025-01-15T10:30:45",
  "entries": [
    {
      "id": 1,
      "input": "Was ist der ChatGPT Logger?",
      "output": "Der ChatGPT Logger ist eine Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen.",
      "timestamp": "2025-01-15T10:31:20"
    },
    {
      "id": 2,
      "input": "Welche Funktionen bietet er?",
      "output": "Er bietet Funktionen zum Speichern, Durchsuchen und Exportieren von Chat-Protokollen.",
      "timestamp": "2025-01-15T10:32:45"
    }
  ]
}
```

**Fehlerantwort** (404 Not Found):
```json
{
  "error": "Not Found",
  "message": "Chat log with ID be8584b2-86d5-4727-98e4-69ac021bba12 not found",
  "timestamp": "2025-01-17T10:15:30"
}
```

### Protokoll aktualisieren

Aktualisiert ein bestehendes Chat-Protokoll.

```
PUT /api/logs/{logId}
```

**Parameter**:
- `logId`: ID des zu aktualisierenden Protokolls

**Request-Body**:
```json
{
  "name": "Aktualisierter Protokollname"
}
```

**Erfolgsantwort** (200 OK):
```json
{
  "id": "be8584b2-86d5-4727-98e4-69ac021bba12",
  "name": "Aktualisierter Protokollname",
  "createdAt": "2025-01-15T10:30:45",
  "entryCount": 5
}
```

### Protokoll löschen

Löscht ein Chat-Protokoll und alle zugehörigen Einträge.

```
DELETE /api/logs/{logId}
```

**Parameter**:
- `logId`: ID des zu löschenden Protokolls

**Erfolgsantwort** (204 No Content)

## Chat-Eintrags-Endpunkte

Diese Endpunkte dienen zur Verwaltung von Chat-Einträgen innerhalb eines Protokolls.

### Alle Einträge eines Protokolls abrufen

```
GET /api/logs/{logId}/entries
```

**Parameter**:
- `logId`: ID des Protokolls
- `page` (optional): Seitennummer für Paginierung (Standard: 0)
- `size` (optional): Anzahl der Einträge pro Seite (Standard: 20)

**Erfolgsantwort** (200 OK):
```json
{
  "content": [
    {
      "id": 1,
      "input": "Was ist der ChatGPT Logger?",
      "output": "Der ChatGPT Logger ist eine Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen.",
      "timestamp": "2025-01-15T10:31:20"
    },
    {
      "id": 2,
      "input": "Welche Funktionen bietet er?",
      "output": "Er bietet Funktionen zum Speichern, Durchsuchen und Exportieren von Chat-Protokollen.",
      "timestamp": "2025-01-15T10:32:45"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "totalElements": 2,
    "totalPages": 1
  }
}
```

### Eintrag hinzufügen

Fügt einen neuen Eintrag zu einem Chat-Protokoll hinzu.

```
POST /api/logs/{logId}/entries
```

**Parameter**:
- `logId`: ID des Protokolls

**Request-Body**:
```json
{
  "input": "Was sind die Vorteile des ChatGPT Loggers?",
  "output": "Die Vorteile sind einfache Protokollierung, strukturierte Speicherung und flexible Exportoptionen."
}
```

**Erfolgsantwort** (201 Created):
```json
{
  "id": 3,
  "input": "Was sind die Vorteile des ChatGPT Loggers?",
  "output": "Die Vorteile sind einfache Protokollierung, strukturierte Speicherung und flexible Exportoptionen.",
  "timestamp": "2025-01-17T11:20:15"
}
```

### Eintrag abrufen

Ruft einen bestimmten Eintrag anhand seiner ID ab.

```
GET /api/logs/{logId}/entries/{entryId}
```

**Parameter**:
- `logId`: ID des Protokolls
- `entryId`: ID des Eintrags

**Erfolgsantwort** (200 OK):
```json
{
  "id": 1,
  "input": "Was ist der ChatGPT Logger?",
  "output": "Der ChatGPT Logger ist eine Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen.",
  "timestamp": "2025-01-15T10:31:20"
}
```

### Eintrag aktualisieren

Aktualisiert einen bestehenden Eintrag.

```
PUT /api/logs/{logId}/entries/{entryId}
```

**Parameter**:
- `logId`: ID des Protokolls
- `entryId`: ID des Eintrags

**Request-Body**:
```json
{
  "input": "Was macht der ChatGPT Logger?",
  "output": "Der ChatGPT Logger protokolliert und archiviert Interaktionen mit ChatGPT in einer strukturierten Form."
}
```

**Erfolgsantwort** (200 OK):
```json
{
  "id": 1,
  "input": "Was macht der ChatGPT Logger?",
  "output": "Der ChatGPT Logger protokolliert und archiviert Interaktionen mit ChatGPT in einer strukturierten Form.",
  "timestamp": "2025-01-15T10:31:20"
}
```

### Eintrag löschen

Löscht einen Eintrag aus einem Chat-Protokoll.

```
DELETE /api/logs/{logId}/entries/{entryId}
```

**Parameter**:
- `logId`: ID des Protokolls
- `entryId`: ID des Eintrags

**Erfolgsantwort** (204 No Content)

## Export/Import-Endpunkte

Diese Endpunkte dienen zum Export und Import von Chat-Protokollen.

### Protokoll exportieren

Exportiert ein einzelnes Protokoll in verschiedenen Formaten.

```
GET /api/export/logs/{logId}
```

**Parameter**:
- `logId`: ID des zu exportierenden Protokolls
- `format` (optional): Exportformat (json, xml, csv, pdf; Standard: json)

**Erfolgsantwort** (200 OK):
```json
{
  "id": "be8584b2-86d5-4727-98e4-69ac021bba12",
  "name": "Beispiel-Chat",
  "createdAt": "2025-01-15T10:30:45",
  "entries": [
    {
      "input": "Was ist der ChatGPT Logger?",
      "output": "Der ChatGPT Logger ist eine Anwendung zum Protokollieren und Archivieren von ChatGPT-Interaktionen.",
      "timestamp": "2025-01-15T10:31:20"
    },
    {
      "input": "Welche Funktionen bietet er?",
      "output": "Er bietet Funktionen zum Speichern, Durchsuchen und Exportieren von Chat-Protokollen.",
      "timestamp": "2025-01-15T10:32:45"
    }
  ]
}
```

### Alle Protokolle exportieren

Exportiert alle Protokolle in verschiedenen Formaten.

```
GET /api/export/logs
```

**Parameter**:
- `format` (optional): Exportformat (json, xml, csv, pdf; Standard: json)

### Protokoll importieren

Importiert ein oder mehrere Protokolle.

```
POST /api/import/logs
```

**Request-Body** (JSON oder XML):
```json
{
  "logs": [
    {
      "name": "Importierter Chat",
      "createdAt": "2025-01-10T15:20:30",
      "entries": [
        {
          "input": "Frage 1",
          "output": "Antwort 1",
          "timestamp": "2025-01-10T15:21:00"
        },
        {
          "input": "Frage 2",
          "output": "Antwort 2",
          "timestamp": "2025-01-10T15:22:30"
        }
      ]
    }
  ]
}
```

**Erfolgsantwort** (200 OK):
```json
{
  "imported": 1,
  "skipped": 0,
  "errors": 0,
  "logs": [
    {
      "id": "5f7d3a21-cb8e-4f8a-9dea-1c5e2bcd4e6f",
      "name": "Importierter Chat",
      "entryCount": 2
    }
  ]
}
```

## Statistik-Endpunkte

Diese Endpunkte bieten statistische Informationen über die protokollierten Daten.

### Gesamtstatistik abrufen

```
GET /api/stats
```

**Erfolgsantwort** (200 OK):
```json
{
  "totalLogs": 10,
  "totalEntries": 152,
  "averageEntriesPerLog": 15.2,
  "oldestLog": "2024-12-01T09:15:30",
  "newestLog": "2025-01-17T11:20:15",
  "mostActiveLog": {
    "id": "be8584b2-86d5-4727-98e4-69ac021bba12",
    "name": "Beispiel-Chat",
    "entryCount": 45
  }
}
```

### Protokollstatistik abrufen

```
GET /api/logs/{logId}/stats
```

**Parameter**:
- `logId`: ID des Protokolls

**Erfolgsantwort** (200 OK):
```json
{
  "entryCount": 45,
  "firstEntry": "2025-01-15T10:31:20",
  "lastEntry": "2025-01-17T09:45:30",
  "averageInputLength": 78.5,
  "averageOutputLength": 156.2,
  "commonWords": ["ChatGPT", "Logger", "Protokoll", "Funktion"]
}
```

## Fehlerbehandlung

Die API verwendet Standard-HTTP-Statuscodes und gibt bei Fehlern einen strukturierten JSON-Körper zurück.

### Fehlerformat

```json
{
  "error": "Fehlertyp",
  "message": "Detaillierte Fehlermeldung",
  "timestamp": "2025-01-17T12:30:45",
  "path": "/api/logs/invalid-id",
  "status": 404
}
```

### Häufige Fehlercodes

- `400 Bad Request`: Ungültige Anfrageparameter oder Syntax
- `404 Not Found`: Ressource nicht gefunden
- `405 Method Not Allowed`: HTTP-Methode nicht unterstützt
- `500 Internal Server Error`: Serverfehler

## Beispiele

### cURL-Beispiele

#### Alle Protokolle abrufen
```bash
curl -X GET http://localhost:5000/api/logs
```

#### Neues Protokoll erstellen
```bash
curl -X POST "http://localhost:5000/api/logs?name=Mein%20Protokoll"
```

#### Eintrag hinzufügen
```bash
curl -X POST http://localhost:5000/api/logs/be8584b2-86d5-4727-98e4-69ac021bba12/entries \
  -H "Content-Type: application/json" \
  -d '{
    "input": "Wie exportiere ich Protokolle?",
    "output": "Sie können Protokolle über den Export-Endpunkt in verschiedenen Formaten exportieren."
  }'
```

### Python-Beispiel

```python
import requests
import json

base_url = "http://localhost:5000/api"

# Alle Protokolle abrufen
response = requests.get(f"{base_url}/logs")
logs = response.json()
print(f"Gefundene Protokolle: {len(logs['content'])}")

# Neues Protokoll erstellen
response = requests.post(f"{base_url}/logs", params={"name": "Python-Test"})
new_log = response.json()
log_id = new_log["id"]
print(f"Neues Protokoll erstellt mit ID: {log_id}")

# Eintrag hinzufügen
entry_data = {
    "input": "Python API-Test",
    "output": "Die API funktioniert mit Python-Requests!"
}
response = requests.post(f"{base_url}/logs/{log_id}/entries", json=entry_data)
print(f"Eintrag hinzugefügt: {response.status_code}")

# Protokoll exportieren
response = requests.get(f"{base_url}/export/logs/{log_id}", params={"format": "json"})
with open("export.json", "w") as f:
    f.write(response.text)
print("Protokoll exportiert nach export.json")
```

### JavaScript-Beispiel

```javascript
const baseUrl = 'http://localhost:5000/api';

// Alle Protokolle abrufen
fetch(`${baseUrl}/logs`)
  .then(response => response.json())
  .then(data => console.log(`Gefundene Protokolle: ${data.content.length}`))
  .catch(error => console.error('Fehler beim Abrufen der Protokolle:', error));

// Neues Protokoll erstellen
fetch(`${baseUrl}/logs?name=JS-Test`, {
  method: 'POST'
})
  .then(response => response.json())
  .then(data => {
    const logId = data.id;
    console.log(`Neues Protokoll erstellt mit ID: ${logId}`);
    
    // Eintrag hinzufügen
    return fetch(`${baseUrl}/logs/${logId}/entries`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({
        input: 'JavaScript API-Test',
        output: 'Die API funktioniert mit JavaScript-Fetch!'
      })
    });
  })
  .then(response => console.log(`Eintrag hinzugefügt: ${response.status}`))
  .catch(error => console.error('Fehler:', error));
```

## OpenAPI/Swagger

Die vollständige API-Dokumentation ist im OpenAPI-Format verfügbar unter:

```
http://localhost:5000/swagger-ui.html
```

Die OpenAPI-Spezifikation kann auch unter folgendem Endpunkt abgerufen werden:

```
http://localhost:5000/v3/api-docs
```

## Versionierung und Kompatibilität

### API-Versionierung

Die aktuelle API-Version ist v1. Zukünftige Versionen werden durch einen Präfix im Pfad gekennzeichnet:

```
/api/v2/logs
```

### Kompatibilitätsrichtlinien

- Bestehende Endpunkte und Parameter werden nicht ohne vorherige Ankündigung entfernt
- Neue Parameter und Felder können jederzeit hinzugefügt werden
- Bei Breaking Changes wird eine neue API-Version eingeführt
- Veraltete Endpunkte werden mindestens 6 Monate nach Ankündigung unterstützt