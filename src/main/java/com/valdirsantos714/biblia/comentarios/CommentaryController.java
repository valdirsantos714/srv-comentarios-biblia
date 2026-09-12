package com.valdirsantos714.biblia.comentarios;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentaryController {

    private final DatabaseListService databaseListService;
    private final DynamicSqliteService dynamicSqliteService;

    public CommentaryController(DatabaseListService databaseListService, DynamicSqliteService dynamicSqliteService) {
        this.databaseListService = databaseListService;
        this.dynamicSqliteService = dynamicSqliteService;
    }

    @GetMapping("/databases")
    public ResponseEntity<List<String>> listDatabases() {
        return ResponseEntity.ok(databaseListService.listDatabases());
    }

    @GetMapping("/db/{db}/commentaries/book/{bookNumber}")
    public ResponseEntity<List<Commentary>> getByBook(@PathVariable String db, @PathVariable Integer bookNumber) {
        String path = databaseListService.resolvePath(db);
        return ResponseEntity.ok(dynamicSqliteService.buscarComentariosPorLivro(path, bookNumber));
    }

    @GetMapping("/db/{db}/commentaries/book/{bookNumber}/chapter/{chapterNumber}")
    public ResponseEntity<List<Commentary>> getByBookChapter(@PathVariable String db, @PathVariable Integer bookNumber, @PathVariable Integer chapterNumber) {
        String path = databaseListService.resolvePath(db);
        return ResponseEntity.ok(dynamicSqliteService.buscarComentariosPorLivroECapitulo(path, bookNumber, chapterNumber));
    }

    @GetMapping("/db/{db}/commentaries/book/{bookNumber}/chapter/{chapterNumber}/verse/{verseNumber}")
    public ResponseEntity<List<Commentary>> getByBookChapterVerse(@PathVariable String db, @PathVariable Integer bookNumber, @PathVariable Integer chapterNumber, @PathVariable Integer verseNumber) {
        String path = databaseListService.resolvePath(db);
        return ResponseEntity.ok(dynamicSqliteService.buscarComentariosPorLivroCapituloVersiculo(path, bookNumber, chapterNumber, verseNumber));
    }
}
