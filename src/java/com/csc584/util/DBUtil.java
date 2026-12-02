package com.csc584.util;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * JDBC connection helper. All database settings live here.
 * Default: Java DB (Derby) network server that comes with NetBeans / JDK 8.
 *
 * To use MySQL instead, change DRIVER, URL, USER and PASSWORD only, e.g.
 *   DRIVER = "com.mysql.jdbc.Driver"
 *   URL    = "jdbc:mysql://localhost:3306/StudentProfilesDB"
 */
public class DBUtil {

    private static final String DRIVER = "org.apache.derby.jdbc.ClientDriver";
    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB;create=true";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    private static boolean tableChecked = false;

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found. Add the 'Java DB Driver' "
                    + "library to the project (Properties > Libraries).", e);
        }
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        ensureTable(con);
        return con;
    }

    /** Safety net: creates the Profile table if database.sql was not run yet. */
    private static synchronized void ensureTable(Connection con) throws SQLException {
        if (tableChecked) {
            return;
        }
        DatabaseMetaData meta = con.getMetaData();
        boolean exists;
        try (ResultSet rs = meta.getTables(null, null, "PROFILE", null)) {
            exists = rs.next();
        }
        if (!exists) {
            try (Statement st = con.createStatement()) {
                st.executeUpdate("CREATE TABLE Profile ("
                        + "studentID VARCHAR(20) NOT NULL PRIMARY KEY, "
                        + "name VARCHAR(100) NOT NULL, "
                        + "programme VARCHAR(100) NOT NULL, "
                        + "email VARCHAR(100) NOT NULL, "
                        + "hobbies VARCHAR(255), "
                        + "introduction VARCHAR(500))");
            }
        }
        tableChecked = true;
    }
}
