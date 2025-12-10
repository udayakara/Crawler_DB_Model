package com.vistora.dbcrawler.api;
import com.vistora.dbcrawler.config.ConfigLoader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ConfigController {
    private final ConfigLoader loader;

    public ConfigController(ConfigLoader loader) {
        this.loader = loader;
    }

    @GetMapping("/api/config")
    public Object getConfig() {
        return loader.getConfig();
    }
}
