package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcSelectQuary {
	//CURD OPRATIONS//
	public static void main(String args[]) {
		//STEP1: LOAD AND RAGISTER DRIVER// --- 	OLD METHOD//
		try {
//			Driver d1 = new Driver();	
//			DriverManager.registerDriver(d1);
			
			//STEP2:[CONNECTION]
			String url= "jdbc:mysql://localhost:3306/Empoyeeinfodb" ;
			String username="root";
			String password="05_Dec_2001";
		Connection con =	DriverManager.getConnection(url,username,password);
		
		//STEP3:CREATE STATEMENT OBJECT//
		Statement  st = con.createStatement();
		
		//STEP4: SEND & EXECUTE QUERY//
		String query = "Select * from Employee ";
	ResultSet resultSet =	st.executeQuery(query);
	//STEP5: PROCESS THE RESULTSET 
	while(resultSet.next())
			{
		System.out.println(resultSet.getInt("sid")+ " "+resultSet.getString("sname")+" "+resultSet.getString("saddress"));
	}
	//STEP:6 CLOSE THE CONNECTION
	con.close();	
		}catch ( Exception e) {
			System.err.println("Erro in SQLDriver"+e.getMessage());	
		}
	}
}
