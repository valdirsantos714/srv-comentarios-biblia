package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.model.Commentary;
import com.valdirsantos714.biblia.comentarios.service.DatabaseListService;
import com.valdirsantos714.biblia.comentarios.service.DynamicSqliteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    @GetMapping({"/db/{db}/commentaries", "/db/{db}/commentaries/book/{bookNumber}", "/db/{db}/commentaries/book/{bookNumber}/chapter/{chapterNumber}", "/db/{db}/commentaries/book/{bookNumber}/chapter/{chapterNumber}/verse/{verseNumber}"})
    public ResponseEntity<List<Commentary>> getCommentaries(
            @PathVariable String db,
            @PathVariable(required = false) Integer bookNumber,
            @PathVariable(required = false) Integer chapterNumber,
            @PathVariable(required = false) Integer verseNumber,
            @RequestParam(required = false, name = "bookNumber") Integer bookNumberParam,
            @RequestParam(required = false, name = "chapterNumber") Integer chapterNumberParam,
            @RequestParam(required = false, name = "verseNumber") Integer verseNumberParam,
            @RequestParam(required = false, name = "book") Integer bookParam,
            @RequestParam(required = false, name = "chapter") Integer chapterParam,
            @RequestParam(required = false, name = "verse") Integer verseParam) {

        Integer resolvedBook = firstNonNull(bookNumberParam, bookParam, bookNumber);
        Integer resolvedChapter = firstNonNull(chapterNumberParam, chapterParam, chapterNumber);
        Integer resolvedVerse = firstNonNull(verseNumberParam, verseParam, verseNumber);

        String path = databaseListService.resolvePath(db);
        List<Commentary> result = dynamicSqliteService.buscarComentarios(path, resolvedBook, resolvedChapter, resolvedVerse);
        return ResponseEntity.ok(result);
    }

    private Integer firstNonNull(Integer... values) {
        for (Integer value : values) {
            if (value != null) {
                return value;
            }
        }
        return null;
    }

}
