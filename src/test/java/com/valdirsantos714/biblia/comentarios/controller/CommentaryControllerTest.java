package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.service.CommentaryService;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CommentaryController.class)
class CommentaryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CommentaryService commentaryService;

    @Test
    void givenExistingComments_whenGetByBook_thenReturnsOkWithList() throws Exception {
        Commentary c1 = new Commentary(1L, 10, 1, 1, 1, 3, "Comentário 1");
        Commentary c2 = new Commentary(2L, 10, 1, 4, 1, 5, "Comentário 2");

        when(commentaryService.buscarPorLivro(eq("Gênesis"))).thenReturn(List.of(c1, c2));

        mockMvc.perform(get("/api/commentaries").param("book", "Gênesis"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].bookNumber").value(10))
                .andExpect(jsonPath("$[0].text").value("Comentário 1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].text").value("Comentário 2"));

        verify(commentaryService).buscarPorLivro(eq("Gênesis"));
    }

    @Test
    void givenNoComments_whenGetByBook_thenReturnsOkWithEmptyList() throws Exception {
        when(commentaryService.buscarPorLivro(eq("Apocalipse"))).thenReturn(List.of());

        mockMvc.perform(get("/api/commentaries").param("book", "Apocalipse"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void givenMissingBookParameter_whenGet_thenReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/commentaries"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void givenInvalidBook_whenGetByBook_thenThrowsIllegalArgumentException() {
        when(commentaryService.buscarPorLivro(eq("Inexistente")))
                .thenThrow(new IllegalArgumentException("Livro bíblico não reconhecido: Inexistente"));

        ServletException ex = assertThrows(ServletException.class, () ->
                mockMvc.perform(get("/api/commentaries").param("book", "Inexistente"))
        );
        assertTrue(ex.getCause() instanceof IllegalArgumentException);
    }

    @Test
    void givenBookParam_whenGetByBook_thenDelegatesToService() throws Exception {
        when(commentaryService.buscarPorLivro(eq("Salmos"))).thenReturn(List.of());

        mockMvc.perform(get("/api/commentaries").param("book", "Salmos"))
                .andExpect(status().isOk());

        verify(commentaryService).buscarPorLivro(eq("Salmos"));
    }
}