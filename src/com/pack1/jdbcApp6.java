package com.pack1;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbcApp6 
{
	
	
	static Scanner sc =new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd= "123";
	
	
	String sqlQuery ="select * from Employee";
	String sqlQuery1 = "select eid,efname,esal from Employee";
	
  
	
	
	public Connection conn()
	{
		Connection conn=null;
		
		try
		{
			Class.forName(driver);
			conn = DriverManager.getConnection(dburl,uname,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return conn;
	}
	
	
	public void mathod1()
	{
		
	}
	
	
	public void method2()
	{
		
		System.out.println("Retring all the Data :");
		try
		{
		   Connection conn = conn();
		   Statement stmt = conn.createStatement(1004,1007);
		   ResultSet rs = stmt.executeQuery(sqlQuery);
		   
		   rs.afterLast();
		   
		   
		   while(rs.previous())
		   {
			   System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+
					            rs.getInt(4)+"  "+rs.getString(5));
		   }
		   
		   System.out.println("----------------------------------------------------------");
		   
		   while(rs.next())
		   {
			   System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+
			            rs.getInt(4)+"  "+rs.getString(5));   
			   
		   }
		   
		   System.out.println("----------------------------------------------------------");

		   rs.absolute(-5);
		   
		   
		   System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+
		            rs.getInt(4)+"  "+rs.getString(5));
		   
		   System.out.println("=========================================================");
		   
		   rs.relative(3);
		   
		   System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+
		            rs.getInt(4)+"  "+rs.getString(5));
		   
		   System.out.println("==========================================================");
		     
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	
	public void method3()
	{
		try
		{
			Connection conn = conn();
			Statement stmt = conn.createStatement(1004,1008);
			ResultSet rs = stmt.executeQuery(sqlQuery1);
			System.out.println("Enter Id do you want to Update :");
			String id = sc.nextLine();
			System.out.println("Enter Your Salary :");
			double sal = sc.nextDouble();
			sc.nextLine();
			
			int counter=0;
			while(rs.next())
			{
				counter++;
				if(id.equals(rs.getString(1)))
				{
					
					System.out.println("");
					rs.updateDouble("esal", sal);
					rs.updateRow();
					
					System.out.println("Data Updated....");
					System.out.println("Do you want to view (y/n) :");
					
				
					
					char choice = sc.nextLine().charAt(0);
					
					switch(choice)
					{
					
					case 'Y','y' :
					{
						rs.absolute(counter);
						System.out.println(rs.getString(2)+"========>"+ rs.getInt(3));
						break;
					}
					
					case 'n','N' :
					{
						System.out.println("Thank You......");
						System.exit(0);
						break;
					}
						
					}
				}
					
						
				
			}
			
			
			
			
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	public static void main(String[] args) 
	{
		jdbcApp6 app6 = new jdbcApp6();
		app6.method2();
		app6.method3();
		

	}

}
