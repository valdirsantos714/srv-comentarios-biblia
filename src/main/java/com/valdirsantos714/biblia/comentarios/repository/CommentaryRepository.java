package com.valdirsantos714.biblia.comentarios.repository;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentaryRepository extends JpaRepository<Commentary, Long> {

    List<Commentary> findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(Integer bookNumber);

    List<Commentary> findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(
            Integer bookNumber,
            Integer chapter
    );

    List<Commentary> findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
            Integer bookNumber,
            Integer chapter,
            String author
    );
}