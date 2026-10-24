package com.valdirsantos714.biblia.comentarios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentarios, Long> {
    List<Comentarios> findByLivro(String livro);
    List<Comentarios> findByLivroAndCapitulo(String livro, Integer capitulo);
    List<Comentarios> findByLivroAndCapituloAndVersiculo(String livro, Integer capitulo, Integer versiculo);
}
