package com.jdbc;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.jdbc.MysqlDataSource;

public class JdbcwithDatasourc {
	public static void main(String args[]) {
		try {
			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username = "root";
			String password = "05_Dec_2001";
			MysqlDataSource ds = new MysqlDataSource();
			ds.setUrl(url);
			ds.setUser(username);
			ds.setPassword(password);
			
			Connection con =	ds.getConnection();
			String query = "SELECT * FROM employee";
			PreparedStatement ps = con.prepareStatement(query);
		ResultSet  ResultSet = ps.executeQuery();
			while(ResultSet.next()) {
				System.out.println(ResultSet.getInt("sid")+ " "+ResultSet.getString("sname")+ " "+ResultSet.getString("saddress") );
			}
			con.close();
		}catch(Exception e) {
			System.out.println("exception in code"+ "  "+ e.getMessage());
		};
		
			}
	};
		


