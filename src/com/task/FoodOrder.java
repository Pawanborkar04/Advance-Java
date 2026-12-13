package com.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class FoodOrder 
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
	
	String sql1 = "select * from food";
	String sql2 = "select price from food where food_id=?";
	String sql3 = "insert into Order1 values(?,?,?,?)";
	String sql4 = "select * from Order1";
	
	public void method1()
	{
		
		try
		{
			Connection conn = getConn();
			PreparedStatement pstmt1 = conn.prepareStatement(sql1);
			 ResultSet rs1 =  pstmt1.executeQuery();
			 
			 
			 System.out.println("Food Menu");
			 while(rs1.next())
			 {
				 System.out.println("  "+rs1.getInt(1)+"  "+rs1.getString(2)+"  "+rs1.getInt(3));
			 }
			
			 System.out.println();
			System.out.println("Enter Food id :");
			int fid = sc.nextInt();
			
			System.out.println("Enter food Quantity :");
			int fqt = sc.nextInt();
			
			
			
			PreparedStatement pstmt2 = conn.prepareStatement(sql2);

			  pstmt2.setInt(1,fid);
			  
			  ResultSet rs2 =  pstmt2.executeQuery();
			  
			  int price = 0;
			  
			  if(rs2.next())
			  {
				    price =rs2.getInt(1);
			  }
			  
			  int totalprice = price*fqt;
			  
			  
			  System.out.println("Food price :"+price);

			  System.out.println("Total price :"+totalprice);
			  
			  
			PreparedStatement pstmt3 =   conn.prepareStatement(sql3);
			
			int oid = (int)(Math.random()*100);
			
			pstmt3.setInt(1, oid);
			pstmt3.setInt(2,fid);
			pstmt3.setInt(3,fqt);
			pstmt3.setInt(4, totalprice);
			
			
			  int row  =pstmt3.executeUpdate();
			  
			  if(row==0)
				  throw new RuntimeException();
			  
			  System.out.println("Row inserted...");
			  
			  
			  
			 PreparedStatement pstmt4  =  conn.prepareStatement(sql4);
			 
			 ResultSet rs4 = pstmt4.executeQuery();
			 
			 System.out.println();
			 
			 while(rs4.next())
			 {
				 System.out.println(rs4.getInt(1)+" "+rs4.getInt(2)+" "+rs4.getInt(3)+"  "+rs4.getInt(4));
			 }
			
	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	
	public static void main(String[] args) {
		FoodOrder o1 = new FoodOrder();
		o1.method1();
	}

}
