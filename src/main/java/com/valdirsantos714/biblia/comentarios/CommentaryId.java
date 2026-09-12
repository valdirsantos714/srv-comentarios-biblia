package com.valdirsantos714.biblia.comentarios;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class CommentaryId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "book_number")
    private Integer bookNumber;

    @Column(name = "chapter_number_from")
    private Integer chapterNumberFrom;

    @Column(name = "verse_number_from")
    private Integer verseNumberFrom;

    @Column(name = "chapter_number_to")
    private Integer chapterNumberTo;

    @Column(name = "verse_number_to")
    private Integer verseNumberTo;
}
