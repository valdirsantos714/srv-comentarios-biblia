package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.service.CommentaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/commentaries")
public class CommentaryController {

    private final CommentaryService commentaryService;

    public CommentaryController(CommentaryService commentaryService) {
        this.commentaryService = commentaryService;
    }

    @GetMapping
    public ResponseEntity<List<Commentary>> buscar(
            @RequestParam("book") String book,
            @RequestParam("chapter") Integer chapter,
            @RequestParam(value = "author", required = false) String author
    ) {
        return ResponseEntity.ok(commentaryService.buscar(book, chapter, author));
    }
}