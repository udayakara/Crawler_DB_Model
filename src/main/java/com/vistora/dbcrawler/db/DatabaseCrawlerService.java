package com.vistora.dbcrawler.db;
import  com.vistora.dbcrawler.config.ConfigLoader;
import  com.vistora.dbcrawler.config.DbConfig;
import  com.vistora.dbcrawler.model.ColumnMeta;
import  com.vistora.dbcrawler.model.ForeignKeyMeta;
import  com.vistora.dbcrawler.model.IndexMeta;
import  com.vistora.dbcrawler.model.TableMeta;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseCrawlerService {
    private final DbConfig config;

    public DatabaseCrawlerService(ConfigLoader loader) {
        this.config = loader.getConfig(); // we already created this earlier
    }

    public List<TableMeta> crawl() throws SQLException {
        List<TableMeta> result = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(
                config.jdbcUrl,
                config.username,
                config.password
        )) {
            DatabaseMetaData meta = conn.getMetaData();

            String schema = null;
            if (config.schemas != null && !config.schemas.isEmpty()) {
                schema = config.schemas.get(0);
            }

            ResultSet tables = meta.getTables(null, schema, "%", new String[]{"TABLE"});
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");

                if (!shouldInclude(tableName)) {
                    continue;
                }

                TableMeta t = new TableMeta();
                t.tableName = tableName;

                // ---- Columns ----
                ResultSet cols = meta.getColumns(null, schema, tableName, "%");
                while (cols.next()) {
                    ColumnMeta col = new ColumnMeta();
                    col.name = cols.getString("COLUMN_NAME");
                    col.sqlType = cols.getInt("DATA_TYPE");
                    col.typeName = cols.getString("TYPE_NAME");
                    col.size = cols.getInt("COLUMN_SIZE");
                    col.nullable = cols.getInt("NULLABLE") == DatabaseMetaData.columnNullable;
                    col.defaultValue = cols.getString("COLUMN_DEF");
                    t.columns.add(col);
                }

                // ---- Primary Keys ----
                ResultSet pks = meta.getPrimaryKeys(null, schema, tableName);
                while (pks.next()) {
                    t.primaryKeys.add(pks.getString("COLUMN_NAME"));
                }

                // ---- Foreign Keys ----
                ResultSet fks = meta.getImportedKeys(null, schema, tableName);
                while (fks.next()) {
                    ForeignKeyMeta fk = new ForeignKeyMeta();
                    fk.fkName = fks.getString("FK_NAME");
                    fk.fkColumn = fks.getString("FKCOLUMN_NAME");
                    fk.pkTable = fks.getString("PKTABLE_NAME");
                    fk.pkColumn = fks.getString("PKCOLUMN_NAME");
                    t.foreignKeys.add(fk);
                }

                // ---- Indexes ----
                ResultSet idx = meta.getIndexInfo(null, schema, tableName, false, false);
                while (idx.next()) {
                    String colName = idx.getString("COLUMN_NAME");
                    if (colName == null) continue; // some indexes (like table stats) have null column
                    IndexMeta im = new IndexMeta();
                    im.indexName = idx.getString("INDEX_NAME");
                    im.nonUnique = idx.getBoolean("NON_UNIQUE");
                    im.columnName = colName;
                    t.indexes.add(im);
                }

                result.add(t);
            }
        }

        return result;
    }

    private boolean shouldInclude(String tableName) {
        // include tables
        if (config.includeTables != null && !config.includeTables.isEmpty()
                && !config.includeTables.contains("*")) {
            if (!config.includeTables.contains(tableName)) {
                return false;
            }
        }

        // exclude tables
        if (config.excludeTables != null && config.excludeTables.contains(tableName)) {
            return false;
        }

        return true;
    }

}
