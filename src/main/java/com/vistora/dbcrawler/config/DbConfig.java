package com.vistora.dbcrawler.config;

import java.util.List;

public class DbConfig {
    public String jdbcUrl;
    public String username;
    public String password;
    public List<String> schemas;
    public List<String> includeTables;
    public List<String> excludeTables;
    public boolean followForeignKeys = true;
    public boolean generateRuntimeClasses = true;
    public String outputDirectory = "generated-src";
}
