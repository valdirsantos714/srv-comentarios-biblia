package com.valdirsantos714.biblia.comentarios.enums;

import com.valdirsantos714.biblia.comentarios.exception.ApiException;
import com.valdirsantos714.biblia.comentarios.exception.ErrorCode;
import org.springframework.http.HttpStatus;

import java.util.Arrays;

public enum CommentaryAuthorEnum {
    SHEDD("Shedd"),
    SPURGEON("Spurgeon");

    private final String displayName;

    CommentaryAuthorEnum(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static CommentaryAuthorEnum fromUserValue(String value) {
        if (value == null || value.isBlank()) {
            throw new ApiException(
                    ErrorCode.SRV_COMENTARIOS_005,
                    HttpStatus.NOT_FOUND
            );
        }

        String normalized = value.trim().toLowerCase();
        return Arrays.stream(values())
                .filter(author -> author.name().toLowerCase().equals(normalized)
                        || author.displayName.equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElseThrow(() -> new ApiException(
                        ErrorCode.SRV_COMENTARIOS_005,
                        HttpStatus.NOT_FOUND
                ));
    }
}
