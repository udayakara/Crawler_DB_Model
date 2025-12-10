package com.vistora.dbcrawler.api;
import com.vistora.dbcrawler.db.DatabaseCrawlerService;
import com.vistora.dbcrawler.model.TableMeta;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
public class MetadataController {
    private final DatabaseCrawlerService crawler;

    public MetadataController(DatabaseCrawlerService crawler) {
        this.crawler = crawler;
    }

    @GetMapping("/api/metadata")
    public List<TableMeta> getMetadata() throws Exception {
        return crawler.crawl();
    }

}
