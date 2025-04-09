package com.chatgpt.logger.web.controller;

import com.chatgpt.logger.web.model.ChatEntry;
import com.chatgpt.logger.web.model.ChatLog;
import com.chatgpt.logger.web.service.WebLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller für die Protokoll-Weboberfläche.
 * Stellt sowohl Web-UI als auch REST-API-Endpunkte bereit.
 */
@Controller
public class LogController {

    private final WebLogService logService;

    @Autowired
    public LogController(WebLogService logService) {
        this.logService = logService;
    }

    /**
     * Startseite mit Übersicht aller Protokolle.
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("logs", logService.getAllLogs());
        return "index";
    }

    /**
     * Detailansicht eines bestimmten Protokolls.
     */
    @GetMapping("/log/{id}")
    public String viewLog(@PathVariable("id") String id, Model model) {
        ChatLog log = logService.findLogById(id);
        if (log == null) {
            return "redirect:/";
        }
        model.addAttribute("log", log);
        model.addAttribute("newEntry", new ChatEntry());
        return "log-detail";
    }

    /**
     * Formular zur Erstellung eines neuen Protokolls.
     */
    @GetMapping("/log/new")
    public String newLogForm() {
        return "new-log";
    }

    /**
     * REST-API: Gibt alle Protokolle zurück.
     */
    @GetMapping("/api/logs")
    @ResponseBody
    public ResponseEntity<List<ChatLog>> getAllLogs() {
        return ResponseEntity.ok(logService.getAllLogs());
    }

    /**
     * REST-API: Erstellt ein neues Protokoll.
     */
    @PostMapping("/api/logs")
    @ResponseBody
    public ResponseEntity<ChatLog> createLog(@RequestBody ChatLog log) {
        if (log == null || log.getName() == null || log.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        ChatLog newLog = logService.createNewLog(log.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(newLog);
    }

    /**
     * REST-API: Gibt ein bestimmtes Protokoll zurück.
     */
    @GetMapping("/api/logs/{id}")
    @ResponseBody
    public ResponseEntity<ChatLog> getLog(@PathVariable("id") String id) {
        ChatLog log = logService.findLogById(id);
        if (log == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(log);
    }

    /**
     * REST-API: Fügt einen Eintrag zu einem Protokoll hinzu.
     */
    @PostMapping("/api/logs/{id}/entries")
    @ResponseBody
    public ResponseEntity<ChatLog> addEntry(@PathVariable("id") String id, @RequestBody ChatEntry entry) {
        if (entry == null || entry.getInput() == null || entry.getInput().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        ChatLog log = logService.addEntryToLog(id, entry);
        if (log == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(log);
    }

    /**
     * REST-API: Löscht ein Protokoll.
     */
    @DeleteMapping("/api/logs/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteLog(@PathVariable("id") String id) {
        if (logService.deleteLog(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Web-UI: Erstellt ein neues Protokoll.
     */
    @PostMapping("/log/create")
    public String createLog(@RequestParam("name") String name) {
        if (name == null || name.trim().isEmpty()) {
            return "redirect:/log/new?error=empty";
        }
        ChatLog log = logService.createNewLog(name);
        return "redirect:/log/" + log.getId();
    }

    /**
     * Web-UI: Fügt einen Eintrag zu einem Protokoll hinzu.
     */
    @PostMapping("/log/{id}/add")
    public String addEntry(@PathVariable("id") String id, 
                          @RequestParam("input") String input, 
                          @RequestParam("output") String output) {
        if (input == null || input.trim().isEmpty()) {
            return "redirect:/log/" + id + "?error=empty";
        }
        
        ChatEntry entry = new ChatEntry(input, output);
        logService.addEntryToLog(id, entry);
        return "redirect:/log/" + id;
    }

    /**
     * Web-UI: Löscht ein Protokoll.
     */
    @PostMapping("/log/{id}/delete")
    public String deleteLogWeb(@PathVariable("id") String id) {
        logService.deleteLog(id);
        return "redirect:/";
    }
}