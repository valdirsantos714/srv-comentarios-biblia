package com.valdirsantos714.biblia.comentarios.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentaryId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer bookNumber;
    private Integer chapterNumberFrom;
    private Integer verseNumberFrom;
    private Integer chapterNumberTo;
    private Integer verseNumberTo;
}
