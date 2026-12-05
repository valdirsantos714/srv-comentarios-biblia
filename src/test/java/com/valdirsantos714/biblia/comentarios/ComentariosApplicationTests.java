package com.valdirsantos714.biblia.comentarios;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import javax.sql.DataSource;

@SpringBootTest(properties = {
        "spring.jpa.properties.hibernate.temp.use_jdbc_metadata_defaults=false",
        "spring.jpa.hibernate.ddl-auto=none",
        "spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect"
})
class ComentariosApplicationTests {

    @MockitoBean
    private DataSource dataSource;

    @Test
    void givenApplicationContext_whenLoading_thenSucceeds() {
    }
}