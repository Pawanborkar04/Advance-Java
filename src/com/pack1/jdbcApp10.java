package com.pack1;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

import com.sun.tools.javac.Main;

public class jdbcApp10 {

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

	void method1() {
		try {
			Connection conn = getconn();
			Statement stmt = conn.createStatement();
					System.out.println("How many Queries you want to add to the batch");
					int no_ofqueries= Integer.parseInt(sc.nextLine());
					
					for(int i=1;i<=no_ofqueries;i++)
					{
						System.out.println("Enter "+ i +" Query");
						stmt.addBatch(sc.nextLine());
						
					}
					System.out.println("All "+no_ofqueries+" Added to the Batch");
					int arr [] = stmt.executeBatch();
					for( int data : arr)
						System.out.println("************* "+ data +" ********************");
					    
			
					stmt.clearBatch();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public static void main(String[] args) {
		jdbcApp10 app10 = new jdbcApp10();
		app10.method1();
	}

}
