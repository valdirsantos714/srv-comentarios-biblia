package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.exception.ApiError;
import com.valdirsantos714.biblia.comentarios.service.CommentaryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/srv-comentarios-biblia/api")
@Tag(name = "Comentários", description = "Consulta de comentários bíblicos por livro e capítulo")
public class CommentaryController {

    private final CommentaryService commentaryService;

    public CommentaryController(CommentaryService commentaryService) {
        this.commentaryService = commentaryService;
    }

    @GetMapping("/commentaries")
    @Operation(
            summary = "Buscar comentários bíblicos",
            description = "Retorna os comentários de um livro e capítulo. É possível filtrar pelo autor Shedd ou Spurgeon."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Consulta dos comentários bíblicos realizada com sucesso",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = Commentary.class)))
            ),
            @ApiResponse(responseCode = "400", description = "Livro ou capítulo inválido", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Livro ou autor não encontrado", content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<Commentary>> buscar(
            @Parameter(description = "Nome, abreviação ou código do livro bíblico", example = "Gênesis", required = true)
            @RequestParam("book") String book,
            @Parameter(description = "Número do capítulo", example = "1", required = true)
            @RequestParam("chapter") Integer chapter,
            @Parameter(description = "Autor do comentário: Shedd ou Spurgeon", example = "Shedd")
            @RequestParam(value = "author", required = false) String author
    ) {
        log.info("Buscando comentários usando os seguintes parâmetros (book={}, chapter={}, author={})", book, chapter, author);
        return ResponseEntity.ok(commentaryService.buscar(book, chapter, author));
    }
}