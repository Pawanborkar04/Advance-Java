package com.pack1;

import java.sql.*;
import java.util.Vector;

public class Connection_pull
{
	private String driver,dburl,dbuname,dbpwd;
	
	Vector<Connection> v = new Vector<Connection>();
	
	public Connection_pull(String driver, String dburl, String dbuname, String dbpwd) 
	{
		this.driver = driver;
		this.dburl = dburl;
		this.dbuname = dbuname;
		this.dbpwd = dbpwd;
		System.out.println();
	}
	void con_initialization()
	{
		System.out.println("Creating 5 connection objects");
		System.out.println("Befor: "+v.size());
		while(v.size()<5)
		{
			try
			{
				Class.forName(driver);
				Connection con = DriverManager.getConnection(dburl, dbuname, dbpwd);
				v.addElement(con);
				System.out.println();
			}
			catch(Exception e)
			{
				e.printStackTrace();
				break;
			}
		}
		System.out.println("After: "+v.size());
		
		for(Object data : v)
			System.out.println(data);		
		System.out.println();
	}
	
	
	public Connection con_Acquisition()
	{
		System.out.println("Assinging Connection object");
		Connection con = null;
		con = v.get(0);
		v.remove(0);
		return con;
	}
	
	void con_return(Connection con)
	{
		System.out.println("Adding to connection object to the vector");
		v.addElement(con);
		System.out.println("After adding the Connection object");
		for(Object data : v)
			System.out.println(data);
		
		System.out.println();
	}
	
}