package com.valdirsantos714.biblia.comentarios.fixtures;

import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import org.springframework.http.HttpStatus;

public final class ExceptionFixture {

    private ExceptionFixture() {
    }

    public static ApiException missingBook() {
        return new ApiException(ErrorCode.SRV_COMENTARIOS_001, HttpStatus.BAD_REQUEST);
    }

    public static ApiException unknownBook() {
        return new ApiException(ErrorCode.SRV_COMENTARIOS_002, HttpStatus.NOT_FOUND);
    }

    public static ApiException missingChapter() {
        return new ApiException(ErrorCode.SRV_COMENTARIOS_003, HttpStatus.BAD_REQUEST);
    }

    public static ApiException invalidChapter() {
        return new ApiException(ErrorCode.SRV_COMENTARIOS_004, HttpStatus.BAD_REQUEST);
    }

    public static ApiException unavailableAuthor() {
        return new ApiException(ErrorCode.SRV_COMENTARIOS_005, HttpStatus.NOT_FOUND);
    }
}
