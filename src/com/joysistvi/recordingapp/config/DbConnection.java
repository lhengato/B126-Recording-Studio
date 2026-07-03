
package com.joysistvi.recordingapp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//JDBC Standard Practice
public class DbConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/music_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    public java.sql.Connection connect () throws SQLException {
        // return connection object
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
             
    
}
// ducking exception