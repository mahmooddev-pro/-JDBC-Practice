package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class Jdbc1 {
	public static void main(String args[]) {
		try {
//			Driver driver = new Driver();
//			DriverManager.registerDriver(driver);  NEW VERSION IN JDBC 4 WE CANT NEED TO CREATE DRIVER CLASS 
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username ="root";
			String password = "05_Dec_2001";
			
			 Connection con = DriverManager.getConnection(url,username,password);
			 System.out.println("conection successfully");
			 
			 
			 Statement st = con.createStatement();
			 
			 String quary = " insert into Employee(`sid`,`sname`,`saddress`)values(3,'shaikh','pune')";
int row	= st.executeUpdate(quary); // excuteUpdate retrun type data int //

System.out.println(row+ "Added successfully");
			 
			 
			 
			 con.close();
			 
			 
					 	
		
			
		}catch(Exception e) {
			System.out.println("error in quary"+ " "+ e.getMessage());
			
		}
	
	
	}
}
