package com.pack1;

import java.sql.Connection;

public class jdbcApp9 
{
	String driver = "oracle.jdbc.OracleDriver";
	String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	String uname = "batch60";
	String pwd = "123";
	
	void methd1()
	{
		System.out.println("Initializing the Connection pool");
		Connection_pull cp = new Connection_pull(driver,dburl,uname,pwd);
		cp.con_initialization();
		
		System.out.println("----User 1-----");
		Connection con1 = cp.con_Acquisition();
		System.out.println("After assinging connection object to the User 1");
		System.out.println();
		
		System.out.println("----User 2-----");
		Connection con2 = cp.con_Acquisition();
		System.out.println("After assinging connection object to the User 2");
		System.out.println();
		
		System.out.println("----User 3-----");
		Connection con3 = cp.con_Acquisition();
		System.out.println("After assinging connection object to the User 3");
		System.out.println();
		
		cp.con_return(con1);
		cp.con_return(con2);
		cp.con_return(con3);
	}
	
	public static void main(String[] args) 
	{
		jdbcApp9 obj = new jdbcApp9();
		obj.methd1();
	}
}