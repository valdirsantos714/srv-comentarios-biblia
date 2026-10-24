package com.valdirsantos714.biblia.comentarios.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.Map;

@ConfigurationProperties(prefix = "app.sqlite")
public class SqliteProperties {

    private String baseDir;
    private Map<String, String> aliases = new HashMap<>();

    public String getBaseDir() {
        return baseDir;
    }

    public void setBaseDir(String baseDir) {
        this.baseDir = baseDir;
    }

    public Map<String, String> getAliases() {
        return aliases;
    }

    public void setAliases(Map<String, String> aliases) {
        this.aliases = aliases == null ? new HashMap<>() : aliases;
    }
}
