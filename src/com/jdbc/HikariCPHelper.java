
package com.jdbc;

import java.sql.Connection;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCPHelper {

    public static Connection getDBconnection() {

        try {

            String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
            String username = "root";
            String password = "05_Dec_2001";

            HikariConfig hc = new HikariConfig();
//Configretion //
            hc.setUsername(username);
            hc.setPassword(password);
            hc.setJdbcUrl(url);
//Connection Created// by hikariCp//
            hc.setIdleTimeout(2000);
            hc.setMaximumPoolSize(5);
            hc.setMinimumIdle(2);

            HikariDataSource hd = new HikariDataSource(hc);

            Connection con = hd.getConnection();

            return con;

        } catch (Exception e) {

            System.out.println("Exception in credentials: " + e.getMessage());

           return null;
        }
    }
}
