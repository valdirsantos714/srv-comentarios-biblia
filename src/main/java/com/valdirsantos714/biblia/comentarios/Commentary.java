package com.valdirsantos714.biblia.comentarios;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "commentaries")
public class Commentary {

    @EmbeddedId
    private CommentaryId id;

    @Column(name = "is_preceding", nullable = false)
    private Boolean isPreceding = false;

    @Column(name = "marker")
    private String marker;

    @Column(name = "text", nullable = false, columnDefinition = "TEXT")
    private String text = "";
}
