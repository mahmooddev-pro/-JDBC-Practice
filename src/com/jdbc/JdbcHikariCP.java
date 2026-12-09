package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class JdbcHikariCP {
	public static void main(String args[]) {
		try {
//			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
//			String username = "root";
//			String password = "05_Dec_2001";
//			
//			HikariConfig  cp= new HikariConfig();
//			cp.setJdbcUrl(url);
//			cp.setUsername(username);
//			cp.setPassword(password);
//			
//			cp.setMaximumPoolSize(2);
//			cp.setIdleTimeout(1000);
//		cp.setMinimumIdle(2);
//		  HikariDataSource hd  = new HikariDataSource(cp);
		  Connection con = HikariCPHelper.getDBconnection();
			
			
//		 Connection con = HikariCPHelper.getDBconnection();
			String query = "SELECT * FROM employee";
		PreparedStatement ps = con.prepareStatement(query);
		ResultSet rs = ps.executeQuery();
		while(rs.next()){
			System.out.println(rs.getInt("sid")+ " "+rs.getString("sname")+ " "+rs.getString("saddress"));
		}
			con.close();
			
			
		}catch(Exception e) {
			System.out.println("Exception in code:"+" "+e.getMessage());
		}
	}

}
