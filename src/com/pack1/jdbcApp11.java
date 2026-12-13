package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;



public class jdbcApp11 
{
	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbname = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd = "123";

	
	
	public Connection getconn() {
		Connection conn = null;
		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(dbname, uname, pwd);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	String sql1 = "insert into emp11 values(?,?)"; 

	
	public void method1()
	{
		try
		{
			Connection conn = getconn();
			
		PreparedStatement pstmt = conn.prepareStatement(sql1);
		
		for(int i=1;i<=3;i++)
		{
		System.out.println("Enter employee Id: ");
		String id=sc.nextLine();
		System.out.println("Enter Employee name: ");
		String name=sc.nextLine();
		pstmt.setString(1,id);
		pstmt.setString(2, name);
		
			pstmt.addBatch();
			
		
		int arr1[]=pstmt.executeBatch();
		for(int data1:arr1)
		{
			pstmt.clearBatch();
			
		}
		}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		jdbcApp11 app11 = new jdbcApp11();
		app11.method1();
	}

}
