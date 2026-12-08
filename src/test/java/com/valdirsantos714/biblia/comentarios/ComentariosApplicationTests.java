package com.valdirsantos714.biblia.comentarios;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.valdirsantos714.biblia.comentarios.repository.CommentaryRepository;

import javax.sql.DataSource;

@SpringBootTest(properties = {
        "spring.flyway.enabled=false",
        "spring.autoconfigure.exclude=org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration,org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration"
})
class ComentariosApplicationTests {

    @MockitoBean
    private DataSource dataSource;

    @MockitoBean
    private CommentaryRepository commentaryRepository;

    @Test
    void givenApplicationContext_whenLoading_thenSucceeds() {
    }
}