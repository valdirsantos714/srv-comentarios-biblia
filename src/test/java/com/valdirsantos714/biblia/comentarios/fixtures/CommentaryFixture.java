package com.valdirsantos714.biblia.comentarios.fixtures;

import com.valdirsantos714.biblia.comentarios.entity.Commentary;
import com.valdirsantos714.biblia.comentarios.entity.Info;

import java.util.List;

public final class CommentaryFixture {

    private CommentaryFixture() {
    }

    public static Info sheddInfo() {
        return Info.builder()
                .id(1L)
                .author("Shedd")
                .description("Comentário da Bíblia Shedd")
                .language("pt")
                .build();
    }

    public static Info spurgeonInfo() {
        return Info.builder()
                .id(2L)
                .author("Spurgeon")
                .description("Comentários devocionais de Spurgeon")
                .language("pt")
                .build();
    }

    public static Commentary genesisCommentary1() {
        return Commentary.builder()
                .id(1L)
                .bookNumber(10)
                .chapterNumberFrom(1)
                .verseNumberFrom(1)
                .chapterNumberTo(1)
                .verseNumberTo(3)
                .text("Comentário 1")
                .info(sheddInfo())
                .build();
    }

    public static Commentary genesisCommentary2() {
        return Commentary.builder()
                .id(2L)
                .bookNumber(10)
                .chapterNumberFrom(1)
                .verseNumberFrom(4)
                .chapterNumberTo(1)
                .verseNumberTo(5)
                .text("Comentário 2")
                .info(sheddInfo())
                .build();
    }

    public static Commentary spurgeonGenesisCommentary() {
        return Commentary.builder()
                .id(3L)
                .bookNumber(10)
                .chapterNumberFrom(1)
                .verseNumberFrom(1)
                .chapterNumberTo(1)
                .verseNumberTo(3)
                .text("Comentário devocional de Spurgeon")
                .info(spurgeonInfo())
                .build();
    }

    public static List<Commentary> genesisComments() {
        return List.of(genesisCommentary1(), genesisCommentary2());
    }
}
