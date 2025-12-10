package com.vistora.dbcrawler.model;

public class ForeignKeyMeta {
    public String fkName;
    public String fkColumn;
    public String pkTable;
    public String pkColumn;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ForeignKeyMeta)) return false;
        ForeignKeyMeta fk = (ForeignKeyMeta) o;
        return fkColumn.equals(fk.fkColumn);
    }

    @Override
    public int hashCode() {
        return fkColumn.hashCode();
    }

}
