package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Iterator;
import java.util.Scanner;

public class jdbcApp8
{
	
	String driver = "oracle.jdbc.OracleDriver";
	String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	String uname ="batch60";
	String pwd = "123";

	Scanner sc = new Scanner(System.in);
	
	
	public Connection Conn()
	{
		Connection conn = null;
		try
		{
			Class.forName(driver);
			conn=DriverManager.getConnection(dburl,uname,pwd);			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return conn;		
	}
	
	public void meth1()
	{
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName(driver);
			Connection con =	DriverManager.getConnection(dburl,uname,pwd);
		    CallableStatement cstmt = con.prepareCall("call insertdata (?,?,?,?,?)");
		    
		    System.out.println("Enter emp id:");
		    String id = sc.nextLine();
		    System.out.println("Enter emp name:");
		    String name = sc.nextLine();
		    System.out.println("Enter emp desg:");
		    String desg = sc.nextLine();
		    System.out.println("Enter emp esal:");
		    int sal = Integer.parseInt(sc.nextLine());
		    float tsal =(float) (sal + (sal*0.10 + sal*0.35));
		    cstmt.setString(1, id);
		    cstmt.setString(2, name);
		    cstmt.setString(3, desg);
		    cstmt.setInt(4, sal);
		   cstmt.setFloat(5, tsal);
		   boolean exe = cstmt.execute();	
		   if(exe)
		   {
			   System.out.println("Data inserted unsuccessful");
		   }
		    else{
		    	System.out.println("Data inserted successfully");
		    }
		    
		    
		} catch (Exception e) {
		
			e.printStackTrace();
		}
		
	}
	
	public void method2()
	{
		try
		{
			Class.forName(driver);
			  Connection conn = DriverManager.getConnection(dburl,uname,pwd);
			  CallableStatement cstmt = conn.prepareCall("{call retriveData(?,?,?,?,?)}");
			  
			  System.out.println("enter Emp id :");
			  String id = sc.nextLine();
			  
			  cstmt.setString(1, id);
			  cstmt.registerOutParameter(2, Types.VARCHAR);
			  cstmt.registerOutParameter(3, Types.VARCHAR);
			  cstmt.registerOutParameter(4, Types.NUMERIC);
			  cstmt.registerOutParameter(5, Types.FLOAT);
			  			  
			  cstmt.execute();
		  
			 // System.out.println("Employee Id :"+cstmt.getString(1));
			  System.out.println("Employee name  :"+cstmt.getString(2));
			  System.out.println("Employee Degisnation :"+cstmt.getString(3));
			  System.out.println("Employee Basic Salary :"+cstmt.getInt(4));			  
			  System.out.println("Employee Total Salary :"+cstmt.getFloat(5));
			  
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
	
	
	
	public void method3()
	{
		try
		{
			Class.forName(driver);
			  Connection conn = DriverManager.getConnection(dburl,uname,pwd);
			  CallableStatement cstmt = conn.prepareCall("{call?:=retrivesal(?)}");				  
			  System.out.println("enter Emp id :");
			  String id =sc.nextLine();
			  
			  cstmt.setString(2, id);
			  
			  cstmt.registerOutParameter(1, Types.FLOAT);
			  cstmt.execute();
			  System.out.println("total salary :"+cstmt.getFloat(1)); 
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
	
	

	public static void main(String[] args)
	{
		
		jdbcApp8 app8 = new jdbcApp8();
//		app8.meth1();
//		app8.method2();
//		app8.method3();
		
		
	}

}
