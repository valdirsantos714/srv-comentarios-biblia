package com.valdirsantos714.biblia.comentarios;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Entidade que representa um comentário sobre um versículo bíblico.
 */
@Entity
@Table(name = "comentarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comentarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String texto;

    @Column(name = "versiculo_id")
    private Long versiculoId;

    @Column(name = "livro")
    private String livro;

    @Column(name = "capitulo")
    private Integer capitulo;

    @Column(name = "versiculo")
    private Integer versiculo;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    @Column(name = "autor")
    private String autor;

    @PrePersist
    protected void onCreate() {
        dataCriacao = LocalDateTime.now();
    }
}