package com.valdirsantos714.biblia.comentarios.mapper;

import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BibleBookMapperTest {

    @Test
    void givenAccentedInput_whenNormalize_thenRemovesAccentsAndPunctuation() {
        assertEquals("genesis", BibleBookMapper.normalize("Gênesis"));
        assertEquals("1 samuel", BibleBookMapper.normalize("1º Samuel"));
        assertEquals("1 samuel", BibleBookMapper.normalize("I Samuel"));
        assertEquals("3 joao", BibleBookMapper.normalize("III João"));
        assertEquals("2 corintios", BibleBookMapper.normalize("2ª Coríntios"));
    }

    @Test
    void givenBlankInput_whenNormalize_thenReturnsEmptyString() {
        assertEquals("", BibleBookMapper.normalize("   "));
    }

    @Test
    void givenFullNameOrAbbreviation_whenToBookNumber_thenReturnsBookNumber() {
        assertEquals(Optional.of(10), BibleBookMapper.toBookNumber("Gênesis"));
        assertEquals(Optional.of(10), BibleBookMapper.toBookNumber("gn"));
        assertEquals(Optional.of(230), BibleBookMapper.toBookNumber("Salmos"));
        assertEquals(Optional.of(230), BibleBookMapper.toBookNumber("sl"));
        assertEquals(Optional.of(470), BibleBookMapper.toBookNumber("Mateus"));
        assertEquals(Optional.of(730), BibleBookMapper.toBookNumber("Apocalipse"));
        assertEquals(Optional.of(730), BibleBookMapper.toBookNumber("revelacao"));
    }

    @Test
    void givenNumericString_whenToBookNumber_thenReturnsBookNumber() {
        assertEquals(Optional.of(10), BibleBookMapper.toBookNumber("10"));
        assertEquals(Optional.of(500), BibleBookMapper.toBookNumber("500"));
    }

    @Test
    void givenNumberedBookInput_whenToBookNumber_thenReturnsBookNumber() {
        assertEquals(Optional.of(90), BibleBookMapper.toBookNumber("1 Samuel"));
        assertEquals(Optional.of(90), BibleBookMapper.toBookNumber("Primeiro Samuel"));
        assertEquals(Optional.of(90), BibleBookMapper.toBookNumber("I Samuel"));
        assertEquals(Optional.of(100), BibleBookMapper.toBookNumber("2 Samuel"));
        assertEquals(Optional.of(100), BibleBookMapper.toBookNumber("II Samuel"));
        assertEquals(Optional.of(710), BibleBookMapper.toBookNumber("3 João"));
        assertEquals(Optional.of(710), BibleBookMapper.toBookNumber("III João"));
        assertEquals(Optional.of(710), BibleBookMapper.toBookNumber("Terceiro João"));
    }

    @Test
    void givenInvalidInput_whenToBookNumber_thenReturnsEmpty() {
        assertTrue(BibleBookMapper.toBookNumber(null).isEmpty());
        assertTrue(BibleBookMapper.toBookNumber("").isEmpty());
        assertTrue(BibleBookMapper.toBookNumber("   ").isEmpty());
        assertTrue(BibleBookMapper.toBookNumber("Livro Inexistente").isEmpty());
        assertTrue(BibleBookMapper.toBookNumber("999").isEmpty());
    }

    @Test
    void givenValidInput_whenToBookNumberOrThrow_thenReturnsBookNumber() {
        assertEquals(10, BibleBookMapper.toBookNumberOrThrow("Gênesis"));
        assertEquals(500, BibleBookMapper.toBookNumberOrThrow("João"));
        assertEquals(730, BibleBookMapper.toBookNumberOrThrow("Apocalipse"));
    }

    @Test
    void givenInvalidInput_whenToBookNumberOrThrow_thenThrowsApiException() {
        ApiException unknownBook = assertThrows(
                ApiException.class,
                () -> BibleBookMapper.toBookNumberOrThrow("Livro Inexistente")
        );
        assertEquals(ErrorCode.SRV_COMENTARIOS_002, unknownBook.getErrorCode());

        ApiException missingBook = assertThrows(ApiException.class,
                () -> BibleBookMapper.toBookNumberOrThrow(null));
        assertEquals(ErrorCode.SRV_COMENTARIOS_001, missingBook.getErrorCode());

        assertThrows(ApiException.class, () -> BibleBookMapper.toBookNumberOrThrow(""));
    }

    @Test
    void givenMixedCaseAndSpaces_whenToBookNumber_thenReturnsBookNumber() {
        assertEquals(Optional.of(10), BibleBookMapper.toBookNumber("  GENESIS  "));
        assertEquals(Optional.of(230), BibleBookMapper.toBookNumber("salmos"));
        assertFalse(BibleBookMapper.toBookNumber("genesis").isEmpty());
    }
}