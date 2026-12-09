package com.valdirsantos714.biblia.comentarios.controller;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.service.CommentaryService;
import com.valdirsantos714.biblia.comentarios.fixtures.CommentaryFixture;
import com.valdirsantos714.biblia.comentarios.fixtures.ExceptionFixture;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.isNull;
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
    void givenBookAndChapter_whenGetWithoutAuthor_thenReturnsComments() throws Exception {
        List<Commentary> comments = CommentaryFixture.genesisComments();

        when(commentaryService.buscar(eq("Gênesis"), eq(1), isNull())).thenReturn(comments);

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Gênesis")
                        .param("chapter", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].bookNumber").value(10))
                .andExpect(jsonPath("$[0].text").value("Comentário 1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].text").value("Comentário 2"));

        verify(commentaryService).buscar(eq("Gênesis"), eq(1), isNull());
    }

    @Test
    void givenBookChapterAndAuthor_whenGet_thenReturnsFilteredComments() throws Exception {
        when(commentaryService.buscar(eq("Gênesis"), eq(1), eq("Shedd"))).thenReturn(List.of());

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Gênesis")
                        .param("chapter", "1")
                        .param("author", "Shedd"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));

        verify(commentaryService).buscar(eq("Gênesis"), eq(1), eq("Shedd"));
    }

    @Test
    void givenUnhandledException_whenGet_thenReturnsInternalServerError() throws Exception {
        when(commentaryService.buscar(eq("Gênesis"), eq(1), isNull()))
                .thenThrow(new RuntimeException("Falha inesperada"));

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Gênesis")
                        .param("chapter", "1"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("SRV_COMENTARIOS_006"))
                .andExpect(jsonPath("$.message").value("Erro interno do servidor"));
    }

    @Test
    void givenMissingBook_whenGet_thenReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/commentaries").param("chapter", "1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void givenMissingChapter_whenGet_thenReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/commentaries").param("book", "Gênesis"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void givenInvalidAuthor_whenGet_thenReturnsNotFound() throws Exception {
        when(commentaryService.buscar(eq("Gênesis"), eq(1), eq("Calvino")))
                .thenThrow(ExceptionFixture.unavailableAuthor());

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Gênesis")
                        .param("chapter", "1")
                        .param("author", "Calvino"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("SRV_COMENTARIOS_005"))
                .andExpect(jsonPath("$.message").value("Autor não disponível"));
    }

    @Test
    void givenInvalidBookOrChapter_whenGet_thenReturnsNotFound() throws Exception {
        when(commentaryService.buscar(eq("Inexistente"), eq(1), isNull()))
                .thenThrow(ExceptionFixture.unknownBook());

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Inexistente")
                        .param("chapter", "1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("SRV_COMENTARIOS_002"));

        when(commentaryService.buscar(eq("Gênesis"), eq(0), isNull()))
                .thenThrow(ExceptionFixture.invalidChapter());

        mockMvc.perform(get("/api/commentaries")
                        .param("book", "Gênesis")
                        .param("chapter", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("SRV_COMENTARIOS_004"))
                .andExpect(jsonPath("$.message").value("Capítulo inválido"));
    }
}