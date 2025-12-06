package com.vistora.crawler.service;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vistora.crawler.config.CrawlerConfig;
import com.vistora.crawler.model.Column;
import com.vistora.crawler.model.ForeignKey;
import com.vistora.crawler.model.Table;

@Service
public class CrawlerService {

    // Protected for testing
    protected Connection getConnection(CrawlerConfig.Database dbConfig) throws SQLException {
        return DriverManager.getConnection(dbConfig.getUrl(), dbConfig.getUsername(), dbConfig.getPassword());
    }

    public List<Table> crawlDatabase(CrawlerConfig.Database dbConfig) throws SQLException {
        List<Table> tables = new ArrayList<>();

        try (Connection conn = getConnection(dbConfig)) {
            DatabaseMetaData metaData = conn.getMetaData();
            String catalog = conn.getCatalog();

            // Get Tables
            try (ResultSet rs = metaData.getTables(catalog, null, "%", new String[] { "TABLE" })) {
                while (rs.next()) {
                    String tableName = rs.getString("TABLE_NAME");
                    Table table = new Table();
                    table.setName(tableName);

                    // Get Columns
                    table.setColumns(getColumns(metaData, catalog, tableName));

                    // Get Primary Keys
                    table.setPrimaryKeys(getPrimaryKeys(metaData, catalog, tableName));

                    // Get Foreign Keys
                    table.setForeignKeys(getForeignKeys(metaData, catalog, tableName));

                    // Get Indexes
                    table.setIndexes(getIndexes(metaData, catalog, tableName));

                    tables.add(table);
                }
            }
        }
        return tables;
    }

    private List<Column> getColumns(DatabaseMetaData metaData, String catalog, String tableName) throws SQLException {
        List<Column> columns = new ArrayList<>();
        try (ResultSet rs = metaData.getColumns(catalog, null, tableName, null)) {
            while (rs.next()) {
                Column col = new Column();
                col.setName(rs.getString("COLUMN_NAME"));
                col.setType(rs.getString("TYPE_NAME"));
                col.setSize(rs.getInt("COLUMN_SIZE"));
                col.setNullable("YES".equals(rs.getString("IS_NULLABLE")));
                col.setAutoIncrement("YES".equals(rs.getString("IS_AUTOINCREMENT")));
                columns.add(col);
            }
        }
        return columns;
    }

    private List<String> getPrimaryKeys(DatabaseMetaData metaData, String catalog, String tableName)
            throws SQLException {
        List<String> pks = new ArrayList<>();
        try (ResultSet rs = metaData.getPrimaryKeys(catalog, null, tableName)) {
            while (rs.next()) {
                pks.add(rs.getString("COLUMN_NAME"));
            }
        }
        return pks;
    }

    private List<ForeignKey> getForeignKeys(DatabaseMetaData metaData, String catalog, String tableName)
            throws SQLException {
        List<ForeignKey> fks = new ArrayList<>();
        try (ResultSet rs = metaData.getImportedKeys(catalog, null, tableName)) {
            while (rs.next()) {
                ForeignKey fk = new ForeignKey();
                fk.setFkName(rs.getString("FK_NAME"));
                fk.setPkTableName(rs.getString("PKTABLE_NAME"));
                fk.setPkColumnName(rs.getString("PKCOLUMN_NAME"));
                fk.setFkColumnName(rs.getString("FKCOLUMN_NAME"));
                fks.add(fk);
            }
        }
        return fks;
    }

    private List<String> getIndexes(DatabaseMetaData metaData, String catalog, String tableName) throws SQLException {
        List<String> indexes = new ArrayList<>();
        try (ResultSet rs = metaData.getIndexInfo(catalog, null, tableName, false, false)) {
            while (rs.next()) {
                String indexName = rs.getString("INDEX_NAME");
                if (indexName != null) {
                    indexes.add(indexName);
                }
            }
        }
        return indexes;
    }
}
