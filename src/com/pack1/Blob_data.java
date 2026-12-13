package com.pack1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Blob_data {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbname = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd = "123";

	String sql1 = "insert into mydata values(?,?)";
	String sql2 = "select pic_data from mydata where id = ?";

	String sql3 = "insert into mydata2 values(?,?)";
	String sql4 = "select file_data from mydata2 where id =?";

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

	public void method1() {
		try {
			Connection conn = getconn();
			PreparedStatement pstmt1 = conn.prepareStatement(sql1);
			System.out.println("Enter Your Id :");
			String id = sc.nextLine();

			FileInputStream fis = new FileInputStream("C:\\Users\\Shree\\Desktop\\IMG-20210517-WA0004.jpg");

			pstmt1.setString(1, id);
			pstmt1.setBlob(2, fis, fis.available());

			int rowCount = pstmt1.executeUpdate();

			if (rowCount == 0) {
				throw new RuntimeException("File Path not Found");
			} else
				System.out.println("Images Inserted");

			fis.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void method2() {
		try {
			Connection conn = getconn();
			PreparedStatement pstmt2 = conn.prepareStatement(sql2);

			System.out.println("Enter Your id :");
			String id = sc.nextLine();

			pstmt2.setString(1, id);

			ResultSet rs = pstmt2.executeQuery();

			FileOutputStream fos = new FileOutputStream("C:\\Users\\Shree\\Desktop\\IMG-20210517-WA0005.jpg");

			if (rs.next()) {
				Blob b = rs.getBlob(1);
				byte arr[] = b.getBytes(1, (int) b.length());
				fos.write(arr);
				System.out.println("pic data retrive from Database ");

			} else
				System.out.println("Retrived failed");

			fos.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void method3() {
		try {
			Connection conn = getconn();
			System.out.println("Passing the file into db");
			PreparedStatement pstmt3 = conn.prepareStatement(sql3);
			pstmt3.setString(1, "102");

			FileReader fr = new FileReader("E:\\item1.txt\"");
			pstmt3.setClob(2, fr);

			int row1 = pstmt3.executeUpdate();

			if (row1 == 0)
				throw new SQLException("text file not found ");

			System.out.println("text file found ");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void method4() {
		System.out.println("retriving File into the database ");
		try {

			Connection conn = getconn();
			PreparedStatement pstmt4 = conn.prepareCall(sql4);
			pstmt4.setString(1, "102");
			
			ResultSet rs = pstmt4.executeQuery();
			if (rs.next()) {
				Clob c = rs.getClob(1);
				Reader data = c.getCharacterStream();
				BufferedReader br = new BufferedReader(data);
				FileWriter fw = new FileWriter("E:\\item2.txt", true);
				String line;
				while ((line = br.readLine()) != null) {
					fw.write(line);
				}
				br.close();
				fw.close();

				System.out.println("Clob Data Retrived");
			} 
			else
			{
				System.out.println();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		Blob_data b = new Blob_data();
		b.method2();
	}

}
