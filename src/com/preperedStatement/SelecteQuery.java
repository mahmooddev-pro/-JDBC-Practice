package com.preperedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.jdbc.Driver;

public class SelecteQuery {
	public static void main(String args[]) {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username = "root";
			String password = "05_Dec_2001";
			Connection con = DriverManager.getConnection(url,username,password);
			String query = "SELECT * FROM employee";
			PreparedStatement pr = con.prepareStatement(query);
		 ResultSet 	ResultSet       = pr.executeQuery();
		 	while(ResultSet.next()) {
		 		System.out.println(ResultSet.getInt("sid")+ " "+ ResultSet.getString("sname")+ " "+ ResultSet.getString("saddress"));
		 	
		 	}
		 	con.close();	
		}catch(Exception e) {
			System.out.println("Exception in code:"+ " "+ e.getMessage());
		
		}
	}
}


	


