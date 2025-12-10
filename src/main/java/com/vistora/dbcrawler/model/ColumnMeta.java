package com.vistora.dbcrawler.model;

public class ColumnMeta {
    public String name;
    public int sqlType;      // java.sql.Types
    public String typeName;  // e.g. VARCHAR
    public int size;
    public boolean nullable;
    public String defaultValue;
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ColumnMeta)) return false;
        return name.equals(((ColumnMeta) o).name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }


}
