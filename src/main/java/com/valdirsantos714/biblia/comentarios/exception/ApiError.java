package com.valdirsantos714.biblia.comentarios.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "ApiError", description = "Estrutura padronizada retornada em falhas da API")
public record ApiError(
        Instant timestamp,
        int status,
        String code,
        String message,
        String path
) {
}
