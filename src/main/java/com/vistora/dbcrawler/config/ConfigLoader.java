package com.vistora.dbcrawler.config;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.File;
@Component
public class ConfigLoader {
    private final DbConfig config;

    public ConfigLoader() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("config/dbconfig.json");
        if (!file.exists()) {
            throw new IllegalStateException("config/dbconfig.json not found");
        }
        this.config = mapper.readValue(file, DbConfig.class);
    }

    public DbConfig getConfig() {
        return config;
    }
}
