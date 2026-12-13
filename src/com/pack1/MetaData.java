package com.pack1;

import java.sql.Connection;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;
import java.sql.ResultSetMetaData;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class MetaData {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbname = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd = "123";

	String query1 = "select EFNAME,ELNAME from employee where EID = ?";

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
			PreparedStatement pstmt1 = conn.prepareStatement(query1);

			System.out.println("Enter Employee Id :");
			String id = sc.nextLine();

			pstmt1.setString(1, id);

			ResultSet rs = pstmt1.executeQuery();

			System.out.println("Connection :");

			DatabaseMetaData dbmd = conn.getMetaData();

			System.out.println(dbmd.getDatabaseProductName());

			System.out.println(dbmd.getDatabaseProductVersion());

			System.out.println(dbmd.getDriverName());

			System.out.println(dbmd.supportsStoredProcedures());
			System.out.println();

			System.out.println("prepareStatement :");

			ParameterMetaData pmdt = pstmt1.getParameterMetaData();

			System.out.println(pmdt.getParameterCount());

			System.out.println(pmdt.getParameterType(1));

			System.out.println(pmdt.getParameterMode(1));

			System.out.println(pmdt.isNullable(1));

			System.out.println();

			System.out.println("Result Set :");

			ResultSetMetaData rsmd = rs.getMetaData();

			System.out.println(rsmd.getColumnCount());

			System.out.println(rsmd.getColumnName(1));

			System.out.println(rsmd.getColumnDisplaySize(1));

			System.out.println(rsmd.isAutoIncrement(1));
			System.out.println();

			System.out.println();

			System.out.println("RowSet");

			RowSetFactory rsf = RowSetProvider.newFactory();
			CachedRowSet crs = rsf.createCachedRowSet();
			crs.setUrl(dbname);
			crs.setUsername(uname);
			crs.setPassword(pwd);
			crs.setCommand("select EFNAME,ELNAME from employee where EID = 101");
			crs.execute();

			ResultSetMetaData rsmd1 = crs.getMetaData();
			System.out.println(rsmd1.getColumnCount());

			System.out.println(rsmd1.getColumnName(1));

			System.out.println(rsmd1.getColumnType(1));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		MetaData app10 = new MetaData();
		app10.method1();

	}

}
