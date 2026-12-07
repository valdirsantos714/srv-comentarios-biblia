package com.valdirsantos714.biblia.comentarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "commentaries")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"text", "info"})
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

    @Column(name = "is_preceding", length = 20)
    private String isPreceding;

    @Column(name = "marker", length = 20)
    private String marker;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "info_id")
    private Info info;

    @Column(columnDefinition = "TEXT")
    private String text;
}