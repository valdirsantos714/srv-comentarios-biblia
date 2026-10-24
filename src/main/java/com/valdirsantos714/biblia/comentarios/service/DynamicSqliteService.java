package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.model.Commentary;
import com.valdirsantos714.biblia.comentarios.model.CommentaryId;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Service
public class DynamicSqliteService {

    public List<Commentary> buscarComentarios(String sqliteFilePath, Integer bookNumber, Integer chapterNumber, Integer verseNumber) {
        List<Commentary> lista = new ArrayList<>();
        String url = "jdbc:sqlite:" + sqliteFilePath;

        StringBuilder sql = new StringBuilder(
                "SELECT book_number, chapter_number_from, verse_number_from, chapter_number_to, verse_number_to, " +
                        "is_preceding, marker, text FROM commentaries WHERE 1 = 1"
        );
        List<Integer> params = new ArrayList<>();

        if (bookNumber != null) {
            sql.append(" AND book_number = ?");
            params.add(bookNumber);
        }
        if (chapterNumber != null) {
            sql.append(" AND chapter_number_from = ?");
            params.add(chapterNumber);
        }
        if (verseNumber != null) {
            sql.append(" AND verse_number_from = ?");
            params.add(verseNumber);
        }

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setInt(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                CommentaryId id = new CommentaryId(
                        rs.getInt("book_number"),
                        rs.getInt("chapter_number_from"),
                        rs.getInt("verse_number_from"),
                        rs.getInt("chapter_number_to"),
                        rs.getInt("verse_number_to")
                );

                Commentary comm = new Commentary(
                        id,
                        rs.getBoolean("is_preceding"),
                        rs.getString("marker"),
                        rs.getString("text")
                );
                lista.add(comm);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Commentary> buscarComentariosPorLivro(String sqliteFilePath, Integer bookNumber) {
        return buscarComentarios(sqliteFilePath, bookNumber, null, null);
    }

    public List<Commentary> buscarComentariosPorLivroECapitulo(String sqliteFilePath, Integer bookNumber, Integer chapterNumber) {
        return buscarComentarios(sqliteFilePath, bookNumber, chapterNumber, null);
    }

    public List<Commentary> buscarComentariosPorLivroCapituloVersiculo(String sqliteFilePath, Integer bookNumber, Integer chapterNumber, Integer verseNumber) {
        return buscarComentarios(sqliteFilePath, bookNumber, chapterNumber, verseNumber);
    }
}
