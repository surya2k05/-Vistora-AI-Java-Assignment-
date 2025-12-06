package com.vistora.crawler.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vistora.crawler.config.ConfigLoader;
import com.vistora.crawler.config.CrawlerConfig;
import com.vistora.crawler.model.Table;
import com.vistora.crawler.service.CrawlerService;
import com.vistora.crawler.service.ModelGeneratorService;

@RestController
@RequestMapping("/api")
public class CrawlerController {

    @Autowired
    private CrawlerService crawlerService;

    @Autowired
    private ModelGeneratorService modelGeneratorService;

    @Autowired
    private ConfigLoader configLoader;

    @PostMapping("/crawl")
    public Object crawlDatabase(@RequestParam(required = false) String configPath) {
        try {
            String path = (configPath != null && !configPath.isEmpty()) ? configPath : "crawler-config.json";
            CrawlerConfig config = configLoader.loadConfig(path);

            if (config.getDatabase() == null) {
                return "Error: 'database' section is missing in " + path;
            }
            return crawlerService.crawlDatabase(config.getDatabase());
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    @PostMapping("/generate")
    public String generateModels(@RequestParam(required = false) String configPath) {
        try {
            String path = (configPath != null && !configPath.isEmpty()) ? configPath : "crawler-config.json";
            CrawlerConfig config = configLoader.loadConfig(path);

            if (config.getDatabase() == null) {
                return "Error: 'database' section is missing in " + path;
            }

            List<Table> tables = crawlerService.crawlDatabase(config.getDatabase());
            modelGeneratorService.generateModels(tables, config.getOutput());

            // Build success message with file list
            java.io.File dir = new java.io.File(config.getOutput().getDirectory());
            // Package structure usually means subdirectories. We'll list recursive or just
            // the package dir if known.
            // Simplified: Listing contents of the base package dir
            java.io.File packageDir = new java.io.File(dir, config.getOutput().getPackageName().replace('.', '/'));

            StringBuilder sb = new StringBuilder(
                    "Success! Generated " + tables.size() + " models in " + packageDir.getPath() + ":\n\n");

            if (packageDir.exists() && packageDir.isDirectory()) {
                java.io.File[] files = packageDir.listFiles((d, name) -> name.endsWith(".java"));
                if (files != null) {
                    for (java.io.File f : files) {
                        sb.append("- ").append(f.getName()).append("\n");
                    }
                }
            } else {
                sb.append("(Directory not found, possibly path issue?)");
            }

            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}
