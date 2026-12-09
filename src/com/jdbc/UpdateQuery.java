package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Statement;


import com.mysql.cj.jdbc.Driver;

public class UpdateQuery {
	public static void main(String args[]) {
		

		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);

			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username = "root";
			String password = "05_Dec_2001";
			Connection con = DriverManager.getConnection(url, username,password);
			 Statement st = con.createStatement();

			 String updateQuery = "update Employee SET sname = 'salman khan' where sid=12";
			 	int row=	st.executeUpdate(updateQuery);
			 		if (row>0){
			 			System.out.println(row+"Update Successfully");
			 			
			 		}else {
			 			System.err.println("Data Not Found!!");
			 		}
			  con.close();	
		}catch(Exception e) {
			System.err.println("Exception in jdbc" + e.getMessage());
			
		}
		
	}

}
