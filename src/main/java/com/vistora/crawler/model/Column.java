package com.vistora.crawler.model;

import lombok.Data;

@Data
public class Column {
    private String name;
    private String type; // SQL Type name
    private int size;
    private boolean isNullable;
    private boolean isAutoIncrement;
}
