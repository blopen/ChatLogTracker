package com.chatgpt.logger.web.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller für Datenbankfunktionen und -informationen.
 */
@Controller
@RequestMapping("/database")
public class DatabaseController {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseController.class);
    
    @Autowired
    private DataSource dataSource;
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    /**
     * Zeigt Informationen über die Datenbank an.
     */
    @GetMapping
    public String showDatabaseInfo(Model model) {
        try {
            Map<String, Object> dbInfo = getDatabaseInfo();
            model.addAttribute("dbInfo", dbInfo);
            model.addAttribute("tables", getDatabaseTables());
            return "database";
        } catch (Exception e) {
            LOGGER.error("Fehler beim Abrufen der Datenbankinformationen", e);
            model.addAttribute("error", "Fehler beim Abrufen der Datenbankinformationen: " + e.getMessage());
            return "error";
        }
    }
    
    /**
     * REST-Endpunkt, der Informationen über die Datenbank zurückgibt.
     */
    @GetMapping("/info")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDatabaseInfoRest() {
        try {
            Map<String, Object> info = new HashMap<>();
            info.put("database", getDatabaseInfo());
            info.put("tables", getDatabaseTables());
            return ResponseEntity.ok(info);
        } catch (Exception e) {
            LOGGER.error("Fehler beim Abrufen der Datenbankinformationen", e);
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    /**
     * Sammelt grundlegende Informationen über die Datenbank.
     */
    private Map<String, Object> getDatabaseInfo() throws Exception {
        Map<String, Object> info = new HashMap<>();
        
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            
            info.put("url", metaData.getURL());
            info.put("driver", metaData.getDriverName());
            info.put("product", metaData.getDatabaseProductName());
            info.put("version", metaData.getDatabaseProductVersion());
            info.put("user", metaData.getUserName());
            
            String h2Version = jdbcTemplate.queryForObject("SELECT H2VERSION() FROM DUAL", String.class);
            info.put("h2Version", h2Version);
        }
        
        return info;
    }
    
    /**
     * Gibt eine Liste aller Tabellen in der Datenbank zurück.
     */
    private List<Map<String, Object>> getDatabaseTables() throws Exception {
        List<Map<String, Object>> tables = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            
            try (ResultSet rs = metaData.getTables(null, "PUBLIC", "%", new String[]{"TABLE"})) {
                while (rs.next()) {
                    Map<String, Object> table = new HashMap<>();
                    String tableName = rs.getString("TABLE_NAME");
                    table.put("name", tableName);
                    
                    // Anzahl der Datensätze ermitteln
                    int count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM " + tableName, Integer.class);
                    table.put("rowCount", count);
                    
                    // Spalteninformationen abrufen
                    List<Map<String, Object>> columns = new ArrayList<>();
                    try (ResultSet colRs = metaData.getColumns(null, "PUBLIC", tableName, "%")) {
                        while (colRs.next()) {
                            Map<String, Object> column = new HashMap<>();
                            column.put("name", colRs.getString("COLUMN_NAME"));
                            column.put("type", colRs.getString("TYPE_NAME"));
                            column.put("size", colRs.getInt("COLUMN_SIZE"));
                            column.put("nullable", colRs.getBoolean("IS_NULLABLE"));
                            columns.add(column);
                        }
                    }
                    table.put("columns", columns);
                    
                    tables.add(table);
                }
            }
        }
        
        return tables;
    }
}