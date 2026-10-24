package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.dto.DatabaseResponseDTO;
import com.valdirsantos714.biblia.comentarios.service.SQLiteReaderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SQLiteController {

    private final SQLiteReaderService readerService;

    public SQLiteController(SQLiteReaderService readerService) {
        this.readerService = readerService;
    }

    @GetMapping({"/api/read-databases", "/api/read-databases/{commentaryName}"})
    public ResponseEntity<List<DatabaseResponseDTO>> readDatabases(
            @PathVariable(required = false) String commentaryName,
            @RequestParam(value = "commentary", required = false) String commentaryParam) {

        String selected = commentaryName != null ? commentaryName : commentaryParam;
        List<DatabaseResponseDTO> result = readerService.readDatabasesForCommentary(selected);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/read-all-databases")
    public ResponseEntity<List<DatabaseResponseDTO>> readAllDatabases() {
        return ResponseEntity.ok(readerService.readAllDatabasesFromDirectory());
    }

}