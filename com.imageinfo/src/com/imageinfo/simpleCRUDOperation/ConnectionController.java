package com.imageinfo.simpleCRUDOperation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

import com.mysql.cj.jdbc.MysqlDataSource;

public class ConnectionController {
    private final String url = "jdbc:mysql://localhost:3306/BankingSystem";
    private final String user = "root";
    private final String pass = "root123";

    private Connection connection;  // for DriverManager or DataSource
    private JdbcRowSet rowSet;      // for JdbcRowSet connection
   

    public ConnectionController(String type) {
    	try {
            switch (type.toLowerCase()) {
                case "driver":
                    // 1️⃣ Using DriverManager
                    connection = DriverManager.getConnection(url, user, pass);
                    System.out.println("✅ Connected via DriverManager");
                    break;

                case "datasource":
                    // 2️⃣ Using MysqlDataSource
                    MysqlDataSource mysqlDb = new MysqlDataSource();
                    mysqlDb.setUrl(url);
                    mysqlDb.setUser(user);
                    mysqlDb.setPassword(pass);
                    connection = mysqlDb.getConnection();
                    System.out.println("✅ Connected via MysqlDataSource");
                    break;

                case "rowset":
                    // 3️⃣ Using JdbcRowSet
                    rowSet = RowSetProvider.newFactory().createJdbcRowSet();
                    rowSet.setUrl(url);
                    rowSet.setUsername(user);
                    rowSet.setPassword(pass);
                    System.out.println("✅ Connected via JdbcRowSet");
                    break;

                default:
                    throw new IllegalArgumentException("Unknown connection type: " + type);
            }
    	}catch(Exception e) {
            	e.printStackTrace();
            }
        
    
	}

	// ✅ Getter for DriverManager or DataSource
    public Connection getConnection() {
        return connection;
    }

    // ✅ Getter for JdbcRowSet
    public JdbcRowSet getRowSet() {
        return rowSet;
    }
}
