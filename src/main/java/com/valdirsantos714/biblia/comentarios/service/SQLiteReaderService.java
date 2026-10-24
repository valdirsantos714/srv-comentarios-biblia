package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.dto.CommentaryDTO;
import com.valdirsantos714.biblia.comentarios.dto.DatabaseResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class SQLiteReaderService {

    private final String baseDir;
    private final Map<String, String> aliases;

    public SQLiteReaderService(
            @Value("${app.sqlite.base-dir}") String baseDir,
            @Value("#{${app.sqlite.aliases:{}}}") Map<String, String> aliases) {
        this.baseDir = baseDir;
        this.aliases = aliases == null ? Map.of() : aliases;
    }

    public List<DatabaseResponseDTO> readAllDatabasesFromDirectory() {
        return readDatabasesFromDirectory(new File(baseDir));
    }

    public List<DatabaseResponseDTO> readDatabasesForCommentary(String commentaryName) {
        String fileName = resolveFileName(commentaryName);
        if (fileName == null) {
            return readAllDatabasesFromDirectory();
        }

        File file = new File(baseDir, fileName);
        return readSingleDatabase(file);
    }

    private List<DatabaseResponseDTO> readDatabasesFromDirectory(File dir) {
        List<DatabaseResponseDTO> responses = new ArrayList<>();
        if (!dir.exists() || !dir.isDirectory()) {
            return responses;
        }

        File[] files = dir.listFiles((d, name) -> name.toLowerCase(Locale.ROOT).endsWith(".sqlite3")
                || name.toLowerCase(Locale.ROOT).endsWith(".db")
                || name.toLowerCase(Locale.ROOT).endsWith(".sqlite"));
        if (files == null) {
            return responses;
        }

        for (File file : files) {
            responses.addAll(readSingleDatabase(file));
        }

        return responses;
    }

    private List<DatabaseResponseDTO> readSingleDatabase(File file) {
        List<DatabaseResponseDTO> responses = new ArrayList<>();
        if (!file.exists() || file.isDirectory()) {
            return responses;
        }

        DatabaseResponseDTO dto = new DatabaseResponseDTO();
        dto.setFileName(file.getName());

        String jdbcUrl = "jdbc:sqlite:" + file.getAbsolutePath();
        try (Connection conn = DriverManager.getConnection(jdbcUrl)) {
            dto.setStatus("SUCCESS");
            dto.setLocale(getLocale(conn));
            dto.setCommentaries(getCommentaries(conn));
        } catch (SQLException e) {
            dto.setStatus("ERROR: " + e.getMessage());
            dto.setCommentaries(new ArrayList<>());
        }

        responses.add(dto);
        return responses;
    }

    private String resolveFileName(String commentaryName) {
        if (commentaryName == null || commentaryName.isBlank()) {
            return null;
        }

        String normalizedInput = commentaryName.trim();
        String normalizedLower = normalizedInput.toLowerCase(Locale.ROOT);

        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            String alias = entry.getKey() == null ? "" : entry.getKey().trim().toLowerCase(Locale.ROOT);
            String fileName = entry.getValue() == null ? "" : entry.getValue().trim();
            if (alias.equals(normalizedLower) || fileName.equalsIgnoreCase(normalizedInput)) {
                return fileName;
            }
        }

        File base = new File(baseDir);
        if (base.exists() && base.isDirectory()) {
            File[] files = base.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        String fileName = file.getName();
                        String fileWithoutExt = stripSqliteExtension(fileName).toLowerCase(Locale.ROOT);
                        String requested = stripSqliteExtension(normalizedInput).toLowerCase(Locale.ROOT);
                        if (fileName.equalsIgnoreCase(normalizedInput)
                                || fileWithoutExt.equals(requested)
                                || fileWithoutExt.equals(normalizedLower)) {
                            return fileName;
                        }
                    }
                }
            }
        }

        String normalizedFileName = commentaryName.trim();
        if (normalizedFileName.toLowerCase(Locale.ROOT).endsWith(".sqlite3")
                || normalizedFileName.toLowerCase(Locale.ROOT).endsWith(".db")
                || normalizedFileName.toLowerCase(Locale.ROOT).endsWith(".sqlite")) {
            return normalizedFileName;
        }

        return null;
    }

    private String stripSqliteExtension(String value) {
        if (value == null) {
            return "";
        }
        String v = value.trim();
        if (v.toLowerCase(Locale.ROOT).endsWith(".sqlite3")) {
            return v.substring(0, v.length() - ".sqlite3".length());
        }
        if (v.toLowerCase(Locale.ROOT).endsWith(".sqlite")) {
            return v.substring(0, v.length() - ".sqlite".length());
        }
        if (v.toLowerCase(Locale.ROOT).endsWith(".db")) {
            return v.substring(0, v.length() - ".db".length());
        }
        return v;
    }

    private String getLocale(Connection conn) {
        String sql = "SELECT locale FROM android_metadata LIMIT 1";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getString("locale");
            }
        } catch (SQLException ignored) {
        }
        return "unknown";
    }

    private List<CommentaryDTO> getCommentaries(Connection conn) {
        List<CommentaryDTO> list = new ArrayList<>();
        String sql = "SELECT book_number, chapter_number_from, verse_number_from, chapter_number_to, verse_number_to, is_preceding, marker, text FROM commentaries";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                CommentaryDTO com = new CommentaryDTO();
                com.setBookNumber(rs.getInt("book_number"));
                com.setChapterFrom(rs.getInt("chapter_number_from"));
                com.setVerseFrom(rs.getInt("verse_number_from"));
                com.setChapterTo(rs.getInt("chapter_number_to"));
                com.setVerseTo(rs.getInt("verse_number_to"));
                com.setPreceding(rs.getBoolean("is_preceding"));
                com.setMarker(rs.getString("marker"));
                com.setText(rs.getString("text"));
                list.add(com);
            }
        } catch (SQLException ignored) {
        }

        return list;
    }

}