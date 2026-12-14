package com.valdirsantos714.biblia.comentarios.exception;

public enum ErrorCode {
    SRV_COMENTARIOS_001("Livro é obrigatório"),
    SRV_COMENTARIOS_002("Livro não encontrado"),
    SRV_COMENTARIOS_003("Capítulo é obrigatório"),
    SRV_COMENTARIOS_004("Capítulo inválido, deve ser zero (para visão geral do livro escolhido) ou outro número positivo"),
    SRV_COMENTARIOS_005("Autor não disponível"),
    SRV_COMENTARIOS_006("Erro interno do servidor");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
