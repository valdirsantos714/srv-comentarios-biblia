package com.valdirsantos714.biblia.comentarios.service;

import com.valdirsantos714.biblia.comentarios.config.SqliteProperties;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class DatabaseListService {

    private final String baseDir;
    private final Map<String, String> aliases;

    public DatabaseListService(SqliteProperties sqliteProperties) {
        this.baseDir = sqliteProperties.getBaseDir();
        this.aliases = sqliteProperties.getAliases() == null ? Map.of() : sqliteProperties.getAliases();
    }

    public List<String> listDatabases() {
        List<String> names = new ArrayList<>();
        File dir = new File(baseDir);
        if (!dir.exists() || !dir.isDirectory()) return names;
        File[] files = dir.listFiles((d, name) -> name.toLowerCase(Locale.ROOT).endsWith(".sqlite")
                || name.toLowerCase(Locale.ROOT).endsWith(".db")
                || name.toLowerCase(Locale.ROOT).endsWith(".sqlite3"));
        if (files == null) return names;
        for (File f : files) names.add(f.getName());
        return names;
    }

    public String resolvePath(String filename) {
        if (filename == null || filename.isBlank()) {
            return baseDir;
        }

        String normalized = filename.trim();
        String aliasFile = aliases.get(normalized);
        if (aliasFile != null && !aliasFile.isBlank()) {
            return new File(baseDir, aliasFile).getAbsolutePath();
        }

        String aliasKey = normalized.toLowerCase(Locale.ROOT);
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(aliasKey)) {
                return new File(baseDir, entry.getValue()).getAbsolutePath();
            }
        }

        File direct = new File(baseDir, normalized);
        if (direct.exists()) {
            return direct.getAbsolutePath();
        }

        File base = new File(baseDir);
        if (base.exists() && base.isDirectory()) {
            File[] files = base.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        String fileName = file.getName();
                        String normalizedFile = stripSqliteExtension(fileName).toLowerCase(Locale.ROOT);
                        String requested = stripSqliteExtension(normalized).toLowerCase(Locale.ROOT);
                        if (normalizedFile.equals(requested) || fileName.equalsIgnoreCase(normalized)) {
                            return file.getAbsolutePath();
                        }
                    }
                }
            }
        }

        return direct.getAbsolutePath();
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
}
