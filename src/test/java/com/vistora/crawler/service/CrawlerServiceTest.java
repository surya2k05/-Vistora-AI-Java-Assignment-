package com.vistora.crawler.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vistora.crawler.config.CrawlerConfig;
import com.vistora.crawler.model.Table;

@ExtendWith(MockitoExtension.class)
public class CrawlerServiceTest {

    @Spy
    private CrawlerService crawlerService;

    @Mock
    private Connection mockConn;

    @Mock
    private DatabaseMetaData mockMetaData;

    @Mock
    private ResultSet mockRs;

    @Test
    public void testCrawlDatabase() throws Exception {
        // Setup Config
        CrawlerConfig.Database dbConfig = new CrawlerConfig.Database();
        dbConfig.setUrl("jdbc:mysql://localhost:3306/test");
        dbConfig.setUsername("user");
        dbConfig.setPassword("pass");

        // Mock JDBC behavior
        doReturn(mockConn).when(crawlerService).getConnection(any());
        when(mockConn.getMetaData()).thenReturn(mockMetaData);
        when(mockConn.getCatalog()).thenReturn("test_db");

        // Mock Tables ResultSet
        when(mockMetaData.getTables(any(), any(), any(), any())).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(true, false); // One table, then end
        when(mockRs.getString("TABLE_NAME")).thenReturn("users");

        // Mock Columns ResultSet (Empty for simplicity in this unit test)
        ResultSet mockColRs = mock(ResultSet.class);
        when(mockMetaData.getColumns(any(), any(), eq("users"), any())).thenReturn(mockColRs);
        when(mockColRs.next()).thenReturn(false);

        // Mock PKs (Empty)
        ResultSet mockPkRs = mock(ResultSet.class);
        when(mockMetaData.getPrimaryKeys(any(), any(), eq("users"))).thenReturn(mockPkRs);
        when(mockPkRs.next()).thenReturn(false);

        // Mock FKs (Empty)
        ResultSet mockFkRs = mock(ResultSet.class);
        when(mockMetaData.getImportedKeys(any(), any(), eq("users"))).thenReturn(mockFkRs);
        when(mockFkRs.next()).thenReturn(false);

        // Execute
        List<Table> tables = crawlerService.crawlDatabase(dbConfig);

        // Verify
        assertEquals(1, tables.size());
        assertEquals("users", tables.get(0).getName());
    }
}
