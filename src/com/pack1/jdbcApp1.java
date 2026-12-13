package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class jdbcApp1 
{
	String driver="oracle.jdbc.OracleDriver";
	String DBurl ="jdbc:oracle:thin:@localhost:1521/FREE";
	String uname="Batch60";
	String pwd ="123";
	
	void connect()
	{
		System.out.println("Connecting to the Database");
		try
		{
			
			Class.forName(driver);
			Connection conn = DriverManager.getConnection(DBurl,uname,pwd);
			System.out.println("Connection Created!!!!");
		
			
			
			conn.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}		
	}
	
	
	
	
	
	public static void main(String[] args)
	{
		jdbcApp1 obj = new jdbcApp1();
		obj.connect();
		
	}

}
