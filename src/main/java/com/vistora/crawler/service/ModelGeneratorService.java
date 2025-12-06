package com.vistora.crawler.service;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.lang.model.SourceVersion;
import javax.lang.model.element.Modifier;

import org.springframework.stereotype.Service;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.TypeSpec;
import com.vistora.crawler.config.CrawlerConfig;
import com.vistora.crawler.model.Column;
import com.vistora.crawler.model.Table;

@Service
public class ModelGeneratorService {

    public void generateModels(List<Table> tables, CrawlerConfig.Output outputConfig) throws IOException {
        File outputDir = new File(outputConfig.getDirectory());
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        for (Table table : tables) {
            generateClass(table, outputConfig.getPackageName(), outputDir);
        }
    }

    private void generateClass(Table table, String packageName, File outputDir) throws IOException {
        String className = sanitize(toClassName(table.getName()));
        TypeSpec.Builder classBuilder = TypeSpec.classBuilder(className)
                .addModifiers(Modifier.PUBLIC)
                .addAnnotation(ClassName.get("lombok", "Data"))
                .addJavadoc("Auto-generated model for table: " + table.getName() + "\n");

        // Fields
        for (Column column : table.getColumns()) {
            Class<?> fieldType = mapType(column.getType());
            String fieldName = sanitize(toCamelCase(column.getName()));

            FieldSpec field = FieldSpec.builder(fieldType, fieldName)
                    .addModifiers(Modifier.PRIVATE)
                    .build();
            classBuilder.addField(field);
        }

        JavaFile javaFile = JavaFile.builder(packageName, classBuilder.build())
                .build();

        javaFile.writeTo(outputDir);
    }

    private Class<?> mapType(String sqlType) {
        // Basic mapping logic
        switch (sqlType.toUpperCase()) {
            case "VARCHAR":
            case "TEXT":
            case "CHAR":
            case "LONGTEXT":
                return String.class;
            case "INT":
            case "INTEGER":
            case "SMALLINT":
            case "TINYINT":
                return Integer.class;
            case "BIGINT":
                return Long.class;
            case "FLOAT":
            case "DOUBLE":
            case "DECIMAL":
                return Double.class;
            case "DATE":
            case "DATETIME":
            case "TIMESTAMP":
                return Date.class;
            case "BIT":
            case "BOOLEAN":
                return Boolean.class;
            default:
                return Object.class;
        }
    }

    private String toClassName(String tableName) {
        String camel = toCamelCase(tableName);
        if (camel.isEmpty())
            return "UnknownTable";
        return camel.substring(0, 1).toUpperCase() + camel.substring(1);
    }

    private String toCamelCase(String s) {
        if (s == null || s.isEmpty())
            return "";
        StringBuilder result = new StringBuilder();
        boolean nextUpper = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '_') {
                if (result.length() > 0) {
                    nextUpper = true;
                }
            } else {
                if (nextUpper) {
                    result.append(Character.toUpperCase(c));
                    nextUpper = false;
                } else {
                    result.append(Character.toLowerCase(c));
                }
            }
        }
        return result.toString();
    }

    private String sanitize(String name) {
        // If the name is a Java keyword (like "true", "class", "int"), prefix it.
        // Also ensure start implies identifier start.
        if (!SourceVersion.isName(name)) {
            return "_" + name;
        }
        return name;
    }
}
