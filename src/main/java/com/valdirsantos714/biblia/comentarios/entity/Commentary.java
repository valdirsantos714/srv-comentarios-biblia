package com.valdirsantos714.biblia.comentarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "commentaries")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"text"})
@Schema(name = "Commentary", description = "Comentário bíblico associado a um livro, capítulo e versículo")
public class Commentary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do comentário", example = "1")
    private Long id;

    @Column(name = "book_number", nullable = false)
    @Schema(description = "Código numérico do livro bíblico", example = "10")
    private Integer bookNumber;

    @Column(name = "chapter_number_from")
    @Schema(description = "Capítulo inicial do comentário", example = "1")
    private Integer chapterNumberFrom;

    @Column(name = "verse_number_from")
    @Schema(description = "Versículo inicial do comentário", example = "1")
    private Integer verseNumberFrom;

    @Column(name = "chapter_number_to")
    @Schema(description = "Capítulo final do intervalo do comentário", example = "1")
    private Integer chapterNumberTo;

    @Column(name = "verse_number_to")
    @Schema(description = "Versículo final do intervalo do comentário", example = "3")
    private Integer verseNumberTo;

    @Column(name = "is_preceding", length = 20)
    @Schema(description = "Indica se o comentário precede o texto bíblico", example = "false")
    private String isPreceding;

    @Column(name = "marker", length = 20)
    @Schema(description = "Marcador associado ao trecho comentado", example = "A")
    private String marker;

    @ManyToOne
    @JoinColumn(name = "info_id")
    @Schema(description = "Informações do autor e do comentário")
    private Info info;

    @Column(columnDefinition = "TEXT")
    @Schema(description = "Texto completo do comentário bíblico")
    private String text;
}