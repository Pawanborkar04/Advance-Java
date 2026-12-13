package com.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;

public class SmartBank 
{
	
	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbname = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd = "123";
	
	
	Connection getConn()
	{
		Connection conn = null;
		
		try
		{
			Class.forName(driver);
			conn=DriverManager.getConnection(dbname,uname,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return conn;
	}
	
	String register = "insert into Customer_registration values(?,?,?,?,?,?,?,?,?)";
	
	
	
	public void Customer_Registration()
	{
		System.out.println("Enter Customer Details ");
		try
		{
			Connection conn = getConn();
			
			System.out.println("Enter Customer Id :");
			String cid = sc.nextLine();
			
			System.out.println("Enter Customer Name :");
			String cname = sc.nextLine();
			
			System.out.println("Enter Date of Birth :");
			String date = sc.nextLine();
			
			System.out.println("Enter Mobile Number :");
			Long Mno = sc.nextLong();sc.nextLine();
			
			System.out.println("Enter Email :");
			String cmail = sc.nextLine();
			
			System.out.println("Enter Address :");
			String cadd = sc.nextLine();
			
			System.out.println("Enter Adhar Number :");
			String cadhar = sc.nextLine();
			
			System.out.println("PAN Number :");
			String pan = sc.nextLine();
			
			System.out.println("Initial Deposite :");
			int ini_amt = sc.nextInt();
			
			System.out.println("Enter pin :");
			String pin = sc.nextLine();
			
			
		  PreparedStatement pstmt1  =  conn.prepareStatement(register);
		  
		  pstmt1.setString(1,cid);
		  pstmt1.setString(2,cname);
		  pstmt1.setString(3, date);
		  pstmt1.setLong(4, Mno);
		  pstmt1.setString(5,cmail);
		  pstmt1.setString(6, cadd);
		  pstmt1.setString(7,cadhar);
		  pstmt1.setString(8, pan);
		  pstmt1.setInt(9, ini_amt);
		  pstmt1.setString(10, pin);
		  
		  int row1 = pstmt1.executeUpdate();
		  
		  if(row1==0)
			  throw new RuntimeException("Registration is not Successful");
			
		  System.out.println("Registration Successful...");
				
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) 
	{
		
		SmartBank bank = new SmartBank();
		System.out.println("================SmatBank==================");
		System.out.println("===================Menu=================");
		
		
		System.out.println("1. Customer Registration");
		System.out.println("2. Customer Login");
		System.out.println("3. Admin Login");
		System.out.println("4. Exit");
		
		System.out.println("Enter Your Choice :");
		int choice = sc.nextInt();
		
		
		
		switch(choice)
		{
		
		case 1 -> 
		{
			bank.Customer_Registration();
			
		}
		case 2 ->
		{
			
		}
		case 3 ->
		case 4 ->
		
		
		}
		
		

	}

}
