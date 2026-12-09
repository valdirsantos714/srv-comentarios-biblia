package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.enums.CommentaryAuthorEnum;
import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import org.springframework.http.HttpStatus;
import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;
import com.valdirsantos714.biblia.comentarios.mapper.BibleBookMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentaryService {

    private final CommentaryRepository repository;

    public CommentaryService(CommentaryRepository repository) {
        this.repository = repository;
    }

    public List<Commentary> buscarPorLivro(String livro) {
        int bookNumber = BibleBookMapper.toBookNumberOrThrow(livro);
        return repository.findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(bookNumber);
    }

    public List<Commentary> buscar(String livro, Integer chapter, String author) {
        int bookNumber = BibleBookMapper.toBookNumberOrThrow(livro);

        if (chapter == null) {
            throw new ApiException(ErrorCode.SRV_COMENTARIOS_003, HttpStatus.BAD_REQUEST);
        }

        if (chapter < 1) {
            throw new ApiException(ErrorCode.SRV_COMENTARIOS_004, HttpStatus.BAD_REQUEST);
        }

        if (author == null || author.isBlank()) {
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