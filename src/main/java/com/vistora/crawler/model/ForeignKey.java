package com.vistora.crawler.model;

import lombok.Data;

@Data
public class ForeignKey {
    private String fkName;
    private String pkTableName;
    private String pkColumnName;
    private String fkColumnName;
}
