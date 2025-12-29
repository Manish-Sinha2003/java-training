package com.imageinfo.simpleCRUDOperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.rowset.JdbcRowSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PreparedStatementExapmple {

    private static final Logger logger =
            LogManager.getLogger(PreparedStatementExapmple.class);

    public static void main(String[] args) {

        logger.info("Application started");

        try {
            logger.info("Initializing ConnectionController using RowSet");
            ConnectionController cc = new ConnectionController("rowset");

            // --- CASE 1: Using DriverManager or DataSource ---
            Connection connection = cc.getConnection();
            if (connection != null) {
                logger.info("Database connection established");

                PreparedStatement ps = connection.prepareStatement(
                        "SELECT * FROM BankAccount",
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                ResultSet rs = ps.executeQuery();
                logger.info("Executing SELECT query on BankAccount table");

                while (rs.next()) {
                    logger.debug("Reading row: {} | {} | {}",
                            rs.getInt(1), rs.getString(2), rs.getString(3));
                }

                rs.close();
                ps.close();
                connection.close();

                logger.info("Database resources closed (Connection, Statement, ResultSet)");
            }

            // --- CASE 2: Using JdbcRowSet ---
            JdbcRowSet rowSet = cc.getRowSet();
            if (rowSet != null) {
                logger.info("JdbcRowSet initialized");

                rowSet.setCommand("SELECT * FROM BankAccount");
                rowSet.execute();

                while (rowSet.next()) {
                    logger.debug("RowSet data: {} | {}",
                            rowSet.getInt(1), rowSet.getString(2));
                }

                logger.info("Inserting new record using RowSet");
                rowSet.moveToInsertRow();
                rowSet.updateString(2, "Pooja");
                rowSet.updateString(3, "Saving");
                rowSet.insertRow();
                rowSet.moveToCurrentRow();

                rowSet.close();
                logger.info("RowSet closed");
            }

        } catch (SQLException e) {
            logger.error("Database error occurred", e);
        }

        logger.info("Application finished");
    }
}
