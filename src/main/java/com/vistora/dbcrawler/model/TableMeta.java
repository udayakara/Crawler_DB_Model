package com.vistora.dbcrawler.model;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class TableMeta {
    public String tableName;
    public Set<ColumnMeta> columns = new LinkedHashSet<>();
    public Set<String> primaryKeys = new LinkedHashSet<>();
    public Set<ForeignKeyMeta> foreignKeys = new LinkedHashSet<>();
    public Set<IndexMeta> indexes = new LinkedHashSet<>();
}
