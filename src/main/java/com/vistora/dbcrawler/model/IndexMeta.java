package com.vistora.dbcrawler.model;

public class IndexMeta {
    public String indexName;
    public boolean nonUnique;
    public String columnName;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IndexMeta)) return false;
        IndexMeta idx = (IndexMeta) o;
        return indexName.equals(idx.indexName);
    }

    @Override
    public int hashCode() {
        return indexName.hashCode();
    }

}
