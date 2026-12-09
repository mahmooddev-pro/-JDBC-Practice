package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcinsertUserInput {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student ID");
		 int  sid =sc.nextInt();
		 System.out.println("Enter Stduent Name");
		 String sname= sc.next();
		 System.out.println("Enter Student Address");
		   String saddress =sc.next();
		   
		   String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
		   String username="root";
		   String password="05_Dec_2001";
		 try {
			  Connection con = DriverManager.getConnection(url,username,password);
			  Statement st = con.createStatement();
			  //String query = "insert into Employee values("+sid+",' "+sname+", ' "+saddress+"')";
			  String query = "insert into Employee values("+sid+", '"+sname+"', '"+saddress+"')";
		int row=	  st.executeUpdate(query);
		if(row>0)
			System.out.println(row +" "+"insert successfully");
		else
		System.out.println("Something is wrong");
		con.close();	 
		 }catch(Exception e) {
			 System.out.println("something is wrong in insert sql query" + e.getMessage());
			 
		 }
	
		
	}

}
