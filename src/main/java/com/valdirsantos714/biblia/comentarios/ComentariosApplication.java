package com.valdirsantos714.biblia.comentarios;

import com.valdirsantos714.biblia.comentarios.config.SqliteProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(SqliteProperties.class)
public class ComentariosApplication {

   public static void main(String[] args) {
       SpringApplication.run(ComentariosApplication.class, args);
   }

}