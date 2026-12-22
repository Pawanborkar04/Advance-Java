package com.register.dao;

import java.sql.Connection;
import java.sql.DriverManager;

import com.register.dao.*;

public class DBConnect 
{
	
	private static Connection  conn = null;
	
	private DBConnect() {}
	
	static 
	{
		try 
		{
			Class.forName(DBinfo.driver);
			conn=DriverManager.getConnection(DBinfo.dbname,DBinfo.uname,DBinfo.pwd);	
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

	public static Connection getCon()
	{
		return conn;
	}
}
