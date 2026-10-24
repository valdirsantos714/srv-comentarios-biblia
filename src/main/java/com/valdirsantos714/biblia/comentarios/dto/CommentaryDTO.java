package com.valdirsantos714.biblia.comentarios.dto;

import lombok.Data;

@Data
public class CommentaryDTO {
private int bookNumber;
private int chapterFrom;
private int verseFrom;
private int chapterTo;
private int verseTo;
private boolean isPreceding;
private String marker;
private String text;
}