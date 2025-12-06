package com.vistora.crawler.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;

@Service
public class ConfigLoader {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private CrawlerConfig cachedConfig;

    public CrawlerConfig loadConfig(String configPath) throws IOException {
        File file = new File(configPath);
        if (!file.exists()) {
            throw new RuntimeException("Configuration file not found: " + configPath);
        }
        cachedConfig = objectMapper.readValue(file, CrawlerConfig.class);
        return cachedConfig;
    }

    public CrawlerConfig getConfig() {
        return cachedConfig;
    }
}
