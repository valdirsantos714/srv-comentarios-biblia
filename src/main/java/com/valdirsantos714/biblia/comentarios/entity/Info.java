package com.valdirsantos714.biblia.comentarios.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "infos")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(name = "Info", description = "Metadados do autor e do comentário bíblico")
public class Info {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único das informações do comentário", example = "1")
    private Long id;

    @Column(name = "author")
    @Schema(description = "Nome do autor", example = "Shedd")
    private String author;

    @Column(name = "description", columnDefinition = "TEXT")
    @Schema(description = "Descrição do comentário bíblico", example = "Comentário da Bíblia SHEDD")
    private String description;

    @Column(name = "language", length = 50)
    @Schema(description = "Idioma do comentário", example = "pt")
    private String language;

    @Column(name = "detailed_info", columnDefinition = "TEXT")
    @Schema(description = "Informações detalhadas sobre o comentário e sua origem")
    private String detailedInfo;
}
