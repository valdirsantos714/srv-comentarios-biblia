package com.valdirsantos714.biblia.comentarios.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commentary {

    private CommentaryId id;
    private Boolean isPreceding = false;
    private String marker;
    private String text = "";
}
