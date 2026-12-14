package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;
import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.fixtures.CommentaryFixture;
import com.valdirsantos714.biblia.comentarios.fixtures.ExceptionFixture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
    void givenBookAndChapterWithoutAuthor_whenBuscar_thenQueriesRepository() {
        Commentary commentary = CommentaryFixture.genesisCommentary1();

        when(repository.findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(10, 1))
                .thenReturn(List.of(commentary));

        List<Commentary> result = service.buscar("Gênesis", 1, null);

        assertEquals(List.of(commentary), result);
        verify(repository).findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(10, 1);
    }

    @Test
    void givenBookChapterAndShedd_whenBuscar_thenFiltersByAuthor() {
        when(repository.findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
                10, 1, "Shedd"
        )).thenReturn(List.of());

        List<Commentary> result = service.buscar("Gênesis", 1, "shedd");

        assertTrue(result.isEmpty());
        verify(repository).findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
                10, 1, "Shedd"
        );
    }

    @Test
    void givenBookChapterAndSpurgeon_whenBuscar_thenFiltersByAuthor() {
        when(repository.findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
                230, 23, "Spurgeon"
        )).thenReturn(List.of());

        service.buscar("Salmos", 23, "Spurgeon");

        verify(repository).findByBookNumberAndChapterNumberFromAndInfoAuthorOrderByVerseNumberFromAsc(
                230, 23, "Spurgeon"
        );
    }

    @Test
    void givenInvalidAuthor_whenBuscar_thenThrowsAndDoesNotUseRepository() {
        ApiException exception = assertThrows(ApiException.class,
                () -> service.buscar("Gênesis", 1, "Calvino"));
        assertEquals(ExceptionFixture.unavailableAuthor().getErrorCode(), exception.getErrorCode());

        verifyNoInteractions(repository);
    }

    @Test
    void givenZeroChapter_whenBuscar_thenReturnsGeneralBookComments() {
        when(repository.findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(10, 0))
                .thenReturn(List.of());

        List<Commentary> result = service.buscar("Gênesis", 0, null);

        assertTrue(result.isEmpty());
        verify(repository).findByBookNumberAndChapterNumberFromOrderByVerseNumberFromAsc(10, 0);
    }

    @Test
    void givenNegativeChapter_whenBuscar_thenThrowsAndDoesNotUseRepository() {
        ApiException exception = assertThrows(ApiException.class,
                () -> service.buscar("Gênesis", -1, null));
        assertEquals(ExceptionFixture.invalidChapter().getErrorCode(), exception.getErrorCode());

        verifyNoInteractions(repository);
    }

    @Test
    void givenUnknownBook_whenBuscar_thenThrowsAndDoesNotUseRepository() {
        ApiException exception = assertThrows(ApiException.class,
                () -> service.buscar("Livro Inexistente", 1, null));
        assertEquals(ExceptionFixture.unknownBook().getErrorCode(), exception.getErrorCode());

        verifyNoInteractions(repository);
    }
}
