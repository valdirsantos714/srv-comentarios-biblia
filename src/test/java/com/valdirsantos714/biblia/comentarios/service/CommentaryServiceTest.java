package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CommentaryServiceTest {

    @Mock
    private CommentaryRepository repository;

    @InjectMocks
    private CommentaryService service;

    @Test
    void givenGenesisBook_whenBuscarPorLivro_thenDelegatesToRepository() {
        Commentary c1 = Commentary.builder()
                .id(1L)
                .bookNumber(10)
                .chapterNumberFrom(1)
                .verseNumberFrom(1)
                .chapterNumberTo(1)
                .verseNumberTo(3)
                .text("Comentário sobre Gênesis 1:1-3")
                .build();
        Commentary c2 = Commentary.builder()
                .id(2L)
                .bookNumber(10)
                .chapterNumberFrom(1)
                .verseNumberFrom(4)
                .chapterNumberTo(1)
                .verseNumberTo(5)
                .text("Comentário sobre Gênesis 1:4-5")
                .build();
        List<Commentary> expected = List.of(c1, c2);

        when(repository.findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(10))
                .thenReturn(expected);

        List<Commentary> result = service.buscarPorLivro("Gênesis");

        assertEquals(expected, result);
        verify(repository, times(1))
                .findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(10);
    }

    @Test
    void givenBookAbbreviation_whenBuscarPorLivro_thenReturnsComments() {
        Commentary c = Commentary.builder()
                .id(1L)
                .bookNumber(230)
                .chapterNumberFrom(23)
                .verseNumberFrom(1)
                .chapterNumberTo(23)
                .verseNumberTo(6)
                .text("Salmo 23")
                .build();
        when(repository.findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(230))
                .thenReturn(List.of(c));

        List<Commentary> result = service.buscarPorLivro("sl");

        assertEquals(1, result.size());
        assertSame(c, result.get(0));
    }

    @Test
    void givenNoCommentsForBook_whenBuscarPorLivro_thenReturnsEmptyList() {
        when(repository.findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(730))
                .thenReturn(List.of());

        List<Commentary> result = service.buscarPorLivro("Apocalipse");

        assertTrue(result.isEmpty());
        verify(repository).findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(730);
    }

    @Test
    void givenUnknownBook_whenBuscarPorLivro_thenThrowsIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.buscarPorLivro("Livro Inexistente")
        );
        assertTrue(ex.getMessage().contains("Livro Inexistente"));
        verifyNoInteractions(repository);
    }

    @Test
    void givenNullOrEmptyBook_whenBuscarPorLivro_thenThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> service.buscarPorLivro(null));
        assertThrows(IllegalArgumentException.class, () -> service.buscarPorLivro(""));

        verify(repository, never())
                .findByBookNumberOrderByChapterNumberFromAscVerseNumberFromAsc(anyInt());
    }
}