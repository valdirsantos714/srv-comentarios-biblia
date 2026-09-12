package com.valdirsantos714.biblia.comentarios;

import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Service
public class DynamicSqliteService {

    public List<Commentary> buscarComentariosPorLivro(String sqliteFilePath, Integer bookNumber) {
        List<Commentary> lista = new ArrayList<>();
        String url = "jdbc:sqlite:" + sqliteFilePath;

        String sql = "SELECT book_number, chapter_number_from, verse_number_from, " +
                "chapter_number_to, verse_number_to, is_preceding, marker, text " +
                "FROM commentaries WHERE book_number = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookNumber);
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

    public List<Commentary> buscarComentariosPorLivroECapitulo(String sqliteFilePath, Integer bookNumber, Integer chapterNumber) {
        List<Commentary> lista = new ArrayList<>();
        String url = "jdbc:sqlite:" + sqliteFilePath;

        String sql = "SELECT book_number, chapter_number_from, verse_number_from, " +
                "chapter_number_to, verse_number_to, is_preceding, marker, text " +
                "FROM commentaries WHERE book_number = ? AND chapter_number_from = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookNumber);
            stmt.setInt(2, chapterNumber);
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

    public List<Commentary> buscarComentariosPorLivroCapituloVersiculo(String sqliteFilePath, Integer bookNumber, Integer chapterNumber, Integer verseNumber) {
        List<Commentary> lista = new ArrayList<>();
        String url = "jdbc:sqlite:" + sqliteFilePath;

        String sql = "SELECT book_number, chapter_number_from, verse_number_from, " +
                "chapter_number_to, verse_number_to, is_preceding, marker, text " +
                "FROM commentaries WHERE book_number = ? AND chapter_number_from = ? AND verse_number_from = ?";

        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookNumber);
            stmt.setInt(2, chapterNumber);
            stmt.setInt(3, verseNumber);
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
}
