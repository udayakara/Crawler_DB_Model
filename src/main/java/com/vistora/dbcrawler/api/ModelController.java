package com.vistora.dbcrawler.api;
import com.vistora.dbcrawler.codegen.ModelGeneratorService;
import com.vistora.dbcrawler.db.DatabaseCrawlerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/models")
public class ModelController {
    private final DatabaseCrawlerService crawler;
    private final ModelGeneratorService generator;

    public ModelController(DatabaseCrawlerService crawler,
                           ModelGeneratorService generator) {
        this.crawler = crawler;
        this.generator = generator;
    }

    @PostMapping("/generate")
    public String generate() throws Exception {
        generator.generate(crawler.crawl());
        return "Models generated successfully";
    }
}
