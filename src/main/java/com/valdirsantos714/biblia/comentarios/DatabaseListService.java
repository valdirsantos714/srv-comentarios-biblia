package com.valdirsantos714.biblia.comentarios;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseListService {

    private final String baseDir;

    public DatabaseListService(@Value("${app.sqlite.base-dir}") String baseDir) {
        this.baseDir = baseDir;
    }

    public List<String> listDatabases() {
        List<String> names = new ArrayList<>();
        File dir = new File(baseDir);
        if (!dir.exists() || !dir.isDirectory()) return names;
        File[] files = dir.listFiles((d, name) -> name.endsWith(".sqlite") || name.endsWith(".db") || name.endsWith(".sqlite3"));
        if (files == null) return names;
        for (File f : files) names.add(f.getName());
        return names;
    }

    public String resolvePath(String filename) {
        return new File(baseDir, filename).getAbsolutePath();
    }
}
