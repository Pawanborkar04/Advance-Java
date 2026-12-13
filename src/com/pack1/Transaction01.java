package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
//import java.sql.Savepoint;
import java.util.Scanner;



public class Transaction01 
{
    Scanner sc = new Scanner(System.in);
	
	String driver = "oracle.jdbc.OracleDriver";
	String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	String uname ="batch60";
	String pwd = "123";
	
	public Connection getconn()
	{
		Connection conn = null;
		try
		{
			Class.forName(driver);
			conn=DriverManager.getConnection(dburl,uname,pwd);
			System.out.println("Connection Created...");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return conn;		
	}
	
	String check = "select BALANCE FROM bank_Account WHERE ACC_NO = ?";
	String query1 = "Update bank_Account set balance = balance - ? where ACC_NO =?";
	String query2 = "Update bank_Account set balance = balance + ? where ACC_NO =?";
	
	public void method1()
	{
		try
		{
			Connection conn = getconn();
			PreparedStatement valide  = conn.prepareStatement(check);
			conn.setAutoCommit(false);
			System.out.println("Enter sender Account number :");
			int sender = sc.nextInt();
			
			System.out.println("Enter Receiver Account No :");
			int receiver = sc.nextInt();
			
			System.out.println("Enter your Transder Amount :");
			int amt = sc.nextInt();
						
			valide.setInt(1, sender);
			
			 ResultSet rs  = valide.executeQuery();
			 
			 int balance = 0;
			 
			 
			 if(rs.next())
			 {
				 
				 balance = rs.getInt(1);
				 
				 if(amt>balance)
				 {
					 throw new RuntimeException("Insufficient balance ");
				 }
				 
				 
				 PreparedStatement withdraw = conn.prepareStatement(query1);
				 withdraw.setInt(1, amt);
				 withdraw.setInt(2, sender);
				 
			 int rowcount1 = withdraw.executeUpdate();
				 
			PreparedStatement deposite = conn. prepareStatement(query2);
				
				deposite.setInt(1, amt);
				deposite.setInt(2, receiver);
				
				int rowCount2  = deposite.executeUpdate();
				System.out.println(rowcount1);
				
				if(rowCount2==1&&rowcount1==1)
				{
					System.out.println("Amount Credited.....");
					
					conn.commit();
					
				}
				else
				{
					conn.rollback();
					throw new RuntimeException("Amount not Crediated...");
					
				}
				 
			 }
			 else
			 {
				 conn.rollback();
				 System.out.println("Transaction is failed!!");
				
			 }

		}
		catch(Exception e)
		{
			
			e.printStackTrace();
			
		}
		
	}

	public static void main(String[] args) 
	{
		
		Transaction01 tra1 = new Transaction01();
		
		tra1.method1();
		
	}

}
