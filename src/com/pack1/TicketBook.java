package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.*;

public class TicketBook 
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
	
	String query1="update trainseatavailability set AVAILABLE_SEATS = AVAILABLE_SEATS - 1  where TRAIN_ID=? and JOURNEY_DATE=? and class=? and AVAILABLE_SEATS>0";
	String query2 ="insert into bookingdetails values(?,?,?,?,?)";
	String query3="select PAYMENT_STATUS from customerpayment where CUSTOMER_ID=?";
	String query4 ="update bookingdetails set STATUS='Confiremed' where booking_id=?";
	
	public void bookTicket()
	{
		System.out.println();
		try
		{
			Connection con = getconn();			
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			con.setAutoCommit(false);  // disable the Auto-Commit mode
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			
			PreparedStatement pstmt = con.prepareStatement(query1);			
			pstmt.setString(1,"12345");
			pstmt.setString(2,"2024-10-10");
			pstmt.setString(3,"Sleeper");
			
			int RowCount = pstmt.executeUpdate(); 
		     if(RowCount==0)
				  throw new RuntimeException("Seat not Locked!!");
			System.out.println("Seat locked Waiting for Payment Process...");
			 
			
			Savepoint sp = con.setSavepoint();	
			
			PreparedStatement pstmt2 = con.prepareStatement(query2);
			
			System.out.println("Enter your Booking Id :");
			String bid = sc.nextLine();
			
			System.out.println("Enter Train id :");
			String tid = sc.nextLine();
			
			System.out.println("Enter Customer Id :");
			String cid = sc.nextLine();
			
			System.out.println("Enter Seat Id :");
			int seatid = sc.nextInt();
			 
			 pstmt2.setString(1,bid);
			 pstmt2.setString(2,tid);
			 pstmt2.setString(3,cid);
			 pstmt2.setInt(4,seatid);
			 pstmt2.setString(5, "Payment Pending");
			 
			 int rowCount2 = pstmt2.executeUpdate();
			 
			 if(rowCount2==0)
				 throw new RuntimeException("Booking Failed....");
			 
			System.out.println("Checking Payment Date.....");
			
			PreparedStatement   pstmt3 = con.prepareStatement(query3);
			pstmt3.setString(1,"c123");
			
			
			ResultSet rs1 = pstmt3.executeQuery();
			String status = "Success";
			
			if(rs1.next())
			{
				status=rs1.getString(1);
			}
				
			if(status.equals("Success"))
			{
					
			 PreparedStatement pstmt4 = con.prepareStatement(query4);
			 pstmt4.setString(1, "B101");
			 int rowCount3 = pstmt4.executeUpdate();
			 
			 if(rowCount3==0)
			 {
				 throw new RuntimeException("Critical Error!!!");
			 }
			 else
			 {	
			 System.out.println("Seat Confiremed.!!!");
			 System.out.println("Ticket Booked...");			 
			 }
			 con.commit();
			}
			 else
				{
					con.rollback(sp);
					
						System.out.println("Transaction Failed...!!");
						System.out.println("Booking failed...");
				}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		
		TicketBook ticket = new TicketBook();
		ticket.bookTicket();
	}

}
