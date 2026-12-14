package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.enums.CommentaryAuthorEnum;
import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;
import com.valdirsantos714.biblia.comentarios.mapper.BibleBookMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CommentaryService {

    private final CommentaryRepository repository;

    public CommentaryService(CommentaryRepository repository) {
        this.repository = repository;
    }

    public List<Commentary> buscar(String livro, Integer chapter, String author) {
        int bookNumber = BibleBookMapper.toBookNumberOrThrow(livro);

        if (chapter == null) {
            log.error("Número do capítulo é nulo (book={}, chapter={}, author={})", livro, chapter, author);
            throw new ApiException(ErrorCode.SRV_COMENTARIOS_003, HttpStatus.BAD_REQUEST);
        }

        if (chapter < 0) {
            log.error("Número do capítulo é inválido, deve ser zero (para visão geral do livro escolhido) ou números positivos (book={}, chapter={}, author={})", livro, chapter, author);
            throw new ApiException(ErrorCode.SRV_COMENTARIOS_004, HttpStatus.BAD_REQUEST);
        }

        if (author == null || author.isBlank()) {
            log.info("Buscando comentários sem filtro de autor (book={}, chapter={}, author={})", livro, chapter, author);
            return repository.findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(
                    bookNumber,
                    chapter
            );
        }

        CommentaryAuthorEnum commentaryAuthorEnum = CommentaryAuthorEnum.fromUserValue(author);
        return repository.findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
                bookNumber,
                chapter,
                commentaryAuthorEnum.getDisplayName()
        );
    }
}