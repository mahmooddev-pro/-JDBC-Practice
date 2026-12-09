package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteQuery {
	public static void main (String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the ID");
	int sid = 	sc.nextInt();
		
		
		try {
			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username = "root";
			String password = "05_Dec_2001";
			
		Connection con =	DriverManager.getConnection(url,username,password);
		
		Statement st = con.createStatement();
		String query = "Delete from Employee where  sid ="+ sid;
		 int row = st.executeUpdate(query);
		if(row>0)
			System.out.println("delete succsesful");
		else
			System.err.println("something is wrong");
		
		
		con.close();
		
			
		}catch(Exception e) {
			System.out.println("jdbc exception"+ " "+ e.getMessage());
		}
	}

}
