package com.vistora.dbcrawler.codegen;
import java.sql.Types;
public class SqlToJavaTypeMapper {
    public static Class<?> map(int sqlType) {
        return switch (sqlType) {
            case Types.INTEGER, Types.SMALLINT -> Integer.class;
            case Types.BIGINT -> Long.class;
            case Types.FLOAT, Types.DOUBLE -> Double.class;
            case Types.DECIMAL, Types.NUMERIC -> java.math.BigDecimal.class;
            case Types.VARCHAR, Types.CHAR, Types.LONGVARCHAR -> String.class;
            case Types.BOOLEAN, Types.BIT -> Boolean.class;
            case Types.DATE -> java.time.LocalDate.class;
            case Types.TIMESTAMP -> java.time.LocalDateTime.class;
            default -> Object.class;
        };
    }
}
