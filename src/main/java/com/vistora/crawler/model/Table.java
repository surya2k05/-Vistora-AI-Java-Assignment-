package com.vistora.crawler.model;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class Table {
    private String name;
    private List<Column> columns = new ArrayList<>();
    private List<String> primaryKeys = new ArrayList<>();
    private List<ForeignKey> foreignKeys = new ArrayList<>();
    private List<String> indexes = new ArrayList<>();
}
