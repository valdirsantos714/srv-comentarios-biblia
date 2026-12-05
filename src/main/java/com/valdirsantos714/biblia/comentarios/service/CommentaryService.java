package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;
import com.valdirsantos714.biblia.comentarios.util.BibleBookMapper;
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
}