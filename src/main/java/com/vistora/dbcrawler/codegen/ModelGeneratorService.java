package com.vistora.dbcrawler.codegen;
import com.squareup.javapoet.*;
import com.vistora.dbcrawler.model.*;
import org.springframework.stereotype.Service;

import javax.lang.model.element.Modifier;
import java.io.File;
import java.io.IOException;
import java.util.List;
@Service
public class ModelGeneratorService {
    public void generate(List<TableMeta> tables) throws IOException {

        File outDir = new File("generated-src");
        if (!outDir.exists()) outDir.mkdirs();

        for (TableMeta table : tables) {

            String className = toClassName(table.tableName);
            TypeSpec.Builder clazz = TypeSpec.classBuilder(className)
                    .addModifiers(Modifier.PUBLIC);

            for (ColumnMeta col : table.columns) {
                Class<?> javaType = SqlToJavaTypeMapper.map(col.sqlType);

                FieldSpec field = FieldSpec.builder(javaType, col.name, Modifier.PRIVATE)
                        .build();

                clazz.addField(field);
            }

            for (ForeignKeyMeta fk : table.foreignKeys) {

                ClassName refType = ClassName.get(
                        "com.vistora.generated",
                        toClassName(fk.pkTable)
                );

                FieldSpec refField = FieldSpec.builder(
                        refType, fk.pkTable, Modifier.PRIVATE
                ).build();

                clazz.addField(refField);
            }


            JavaFile javaFile = JavaFile.builder(
                    "com.vistora.generated", clazz.build()
            ).build();

            javaFile.writeTo(outDir.toPath());
        }
    }

    private String toClassName(String table) {
        return Character.toUpperCase(table.charAt(0)) + table.substring(1);
    }
}
