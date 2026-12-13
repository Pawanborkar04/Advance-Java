package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;


public class transaction2 {

	Scanner sc = new Scanner(System.in);

	String driver = "oracle.jdbc.OracleDriver";
	String dburl = "jdbc:oracle:thin:@localhost:1521:free";
	String uname = "batch60";
	String pwd = "123";

	public Connection getconn() {
		Connection conn = null;
		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(dburl, uname, pwd);
			System.out.println("Connection Created...");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}

	String check = "select AVAILABILY_SEATS from seatAvailability where movie_id = ?";
	String insert = "insert into MovieBookingDetails values(?,?,?,?,?)";
	String Status = "select PAYMENT_STATUS from  Cuspayment where CUSTOMER_ID=?";
	String upstatus = "update MovieBookingDetails set status='Confirmed' where Booking_ID= ?";
	String seatUp = "update seatAvailability set AVAILABILY_SEATS = AVAILABILY_SEATS - 1 where MOVIE_ID = ?";

	public void Bookticket() {
		try {
			Connection conn = getconn();

			conn.setAutoCommit(false);

			PreparedStatement valid = conn.prepareStatement(check);

			System.out.println("Enter Movie Id :");
			String mvid = sc.nextLine();

			valid.setString(1, mvid);
			ResultSet rs = valid.executeQuery();

			if (rs.next())
				if (rs.getInt(1) == 0)
					throw new RuntimeException("Seat not Availble");

		 
		  
			
			System.out.println("Seat locked Waiting for Payment Process...");

			Savepoint sp = conn.setSavepoint();
			
			PreparedStatement ps1   =  conn.prepareStatement(seatUp);
			
			ps1.setString(1, mvid);
			
			int rowCount   = ps1.executeUpdate();
			
			if(rowCount==0)
			{
				throw new RuntimeException("Error Seat Cancle...");
			}

			PreparedStatement insertdata = conn.prepareStatement(insert);

			System.out.println("Enter your Booking Id :");
			String bid = sc.nextLine();

			System.out.println("Enter Customer ID :");
			String cid = sc.nextLine();

			System.out.println("Enter Seat Number :");
			String sno = sc.nextLine();

			insertdata.setString(1, bid);
			insertdata.setString(2, mvid);
			insertdata.setString(3, cid);
			insertdata.setString(4, sno);
			insertdata.setString(5, "Pending Payment");

			int rowcount2 = insertdata.executeUpdate();

			if (rowcount2 == 0)
				throw new RuntimeException("Booking Failed....");

			System.out.println("Ticketed Booked...");

			PreparedStatement st = conn.prepareStatement(Status);

			st.setString(1, cid);

			ResultSet rs1 = st.executeQuery();

			if (!rs1.next()) {
				System.out.println("Payment Not Found!!");
				
//				System.out.println("You want to pay (Y/N) :");
				
				
				
			}

			String result = rs1.getString("PAYMENT_STATUS");
			if (!result.equals("Success")) {
				conn.rollback(sp);
				throw new RuntimeException("Payment is Pending");
			}

			else {

				PreparedStatement upst = conn.prepareStatement(upstatus);
				upst.setString(1, bid);

				int rowcount3 = upst.executeUpdate();

				if (rowcount3 == 0) {
					throw new RuntimeException("Status Not Updated!!");

				} else {
					System.out.println("Seat Conformed..!!");
					System.out.println("Thank you..");
				}
				conn.commit();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		transaction2 t1 = new transaction2();
		t1.Bookticket();
	}

}
