package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;



public class CallebleStaement {
	public static void main(String args[]) {
	try {
		String proc = "{ call GetInformation ()}";
		Connection connnection = HikariCPHelper.getDBconnection();
		CallableStatement colleblestatement = connnection.prepareCall(proc);
//		colleblestatement.setInt(1, 1);
//		colleblestatement.setInt(2, 2);
		 ResultSet resulteset =colleblestatement.executeQuery();
		 while(resulteset.next()) {
			 System.out.println(resulteset.getInt("sid")+ " "+resulteset.getString("sname")+ " "+resulteset.getString("saddress"));
		 }
		 connnection.close();
	}catch(Exception e) {
		System.out.println("exception in colleble code:"+ " "+e.getMessage());
		
	}
	}

}
