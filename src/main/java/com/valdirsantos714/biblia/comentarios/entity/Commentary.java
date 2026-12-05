package com.valdirsantos714.biblia.comentarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "commentaries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commentary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_number", nullable = false)
    private Integer bookNumber;

    @Column(name = "chapter_number_from")
    private Integer chapterNumberFrom;

    @Column(name = "verse_number_from")
    private Integer verseNumberFrom;

    @Column(name = "chapter_number_to")
    private Integer chapterNumberTo;

    @Column(name = "verse_number_to")
    private Integer verseNumberTo;

    @Column(columnDefinition = "TEXT")
    private String text;
}