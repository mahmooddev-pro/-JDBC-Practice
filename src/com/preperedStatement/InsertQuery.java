package com.preperedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.jdbc.Driver;

public class InsertQuery {
	public static void main(String args[]) {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			String url = "jdbc:mysql://localhost:3306/Empoyeeinfodb";
			String username ="root";
			String password = "05_Dec_2001";
			
		Connection con = 	DriverManager.getConnection(url,username,password);
			String query = "insert into employee (sid,sname,saddress)values (?,?,?)";
			PreparedStatement st = con.prepareStatement(query);
			st.setInt(1, 4);
			st.setString(2, "danish zain");
			st.setString(3,"ahemadput");
		int 	ResultSet   = st.executeUpdate();
		if(ResultSet>0) {
			System.out.println(ResultSet+ " "+ "UPDATE SUCCESSFUL");
		
		}else
			System.err.println("SOMETHING WENTS WROND");
	
			

		
		con.close();
			
			
			
			}catch(Exception e) {
				System.out.println("Eception in code"+ " "+ e.getMessage());}
			}
		}
		
