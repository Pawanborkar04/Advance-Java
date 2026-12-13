package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbcApp4 
{
	static String Driver="oracle.jdbc.OracleDriver";
	static String DBurl ="jdbc:oracle:thin:@localhost:1521/FREE";
	static String uname="Batch60";
	static String pwd ="123";
	
	Scanner sc =new Scanner(System.in);
	
	public Connection connect()
	{
		Connection conn =null;
		try
		{
			Class.forName(Driver);
		    conn =DriverManager.getConnection(DBurl,uname,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return conn;
	}
	
	public void patientOperation() {
	    try {
	        Connection conn = connect();
	        PreparedStatement pstmt = conn.prepareStatement("Insert into patient values(?,?,?,?)");
	        PreparedStatement pstmt1 = conn.prepareStatement("select * from patient");
	        PreparedStatement pstmt2 = conn.prepareStatement("select * from patient where pid=?");
	        PreparedStatement pstmt3 = conn.prepareStatement("Update patient set page=? where pid=?");
            PreparedStatement pstmt4 = conn.prepareStatement("delete from patient where pid=?");
	        while(true) 
	        {
	            System.out.println("Welcome to Patient Database");
	            System.out.println("1. Adding Patient Data");
	            System.out.println("2. View Patient Data");
	            System.out.println("3. Retrive Patient Data");
	            System.out.println("4. Update Patient Data");
	            System.out.println("5. Delete Patient Data");
	            System.out.println("6. Exit");
	            
	            System.out.println("Enter Your Choice :");
	            int choice = sc.nextInt();sc.nextLine(); 
	            
	            switch (choice) 
	            {
	                case 1 -> 
	                {
	               
	                    System.out.println("Enter Patient Id");
	                    String pid1 = sc.nextLine();

	                    System.out.println("Enter Patient name");
	                    String pname1 = sc.nextLine();

	                    System.out.println("Enter Patient Age");
	                    int page = sc.nextInt();

	                    System.out.println("Enter Patient Contant");
	                    long pcontant = sc.nextLong();
	                    sc.nextLine(); 

	                    pstmt.setString(1, pid1);
	                    pstmt.setString(2, pname1);
	                    pstmt.setInt(3, page);
	                    pstmt.setLong(4, pcontant);

	                    int rowCount = pstmt.executeUpdate();

	                    if (rowCount == 1)
	                    {
	                        System.out.println(pid1 +"Record Inserted..!");
	                    } 
	                    else 
	                    {
	                        System.out.println("Record Insreted Failed..");
	                    }
	                    
	                }

	                case 2 -> 
	                {
	                    System.out.println("View Patient Data");
	                    try
	                    {
	                    	ResultSet rs = pstmt1.executeQuery();
	                        while (rs.next()) 
	                        {
	                            System.out.println(
	                            	rs.getString(1)+"   "+
	                                rs.getString(2)+"   "+
	                                rs.getInt(3)+"   "+
	                                rs.getLong(4));	                            
	                        }
	                        rs.close();
	                    }
	                    catch (Exception e) 
	                    {
							e.printStackTrace();
						}
	                   System.out.println();  
	                }

	                case 3 -> 
	                {
	                	System.out.println("Retrieve Patient Data");
	                	try
	                	{
	                		System.out.println("Enter Patient id:");
		                	String pid1 = sc.nextLine();
	                		pstmt2.setString(1, pid1);
	                		
	                		ResultSet rs = pstmt2.executeQuery();
	                		rs.next();
	                		
	                			System.out.println(rs.getString(1)+"   "+
	                								rs.getString(2)+"   "+
	                								rs.getInt(3)+"   "+
	                								rs.getLong(4));
	                						 
	                		rs.close();
	                	}
	                	catch(Exception e)
	                	{
	                		e.printStackTrace();
	                	}
	                	
	                	System.out.println();
	                }

	                case 4 -> 
	                {
	                	System.out.println("Update Patient Data");
	                	
	                	try
	                	{
	                		System.out.println("Enter age for Update :");
	                		int page =sc.nextInt();sc.nextLine();
	                		
	                		System.out.println("Enter id :");
	                		String pid = sc.nextLine();
	                		
	                		pstmt3.setInt(1, page);
	                		pstmt3.setString(2,pid);
	                		
	                		int rowcount = pstmt3.executeUpdate();
	                		
	                		if(rowcount==1)
	                		{
	                			System.out.println("Record Update Successfully...");
	                   		}
	                		else
	                		{
	                			System.out.println("Record Updation Failed.");
	                		}
	                			                            		
	                	}
	                	catch(Exception e)
	                	{
	                		e.printStackTrace();	                		
	                	}   
	                	
	                	System.out.println();
	                	
	                	
	                }

	                case 5 ->
	                {
	                	System.out.println("Delete Patient Data");
	                	
	                	try
	                	{
	                		System.out.println("Enter patient id :");
	                		String pid1 = sc.nextLine();
	                		
	                		pstmt4.setString(1, pid1);
	                		
	                		int rowcount = pstmt4.executeUpdate();
	                		
	                		if(rowcount==1)
	                		{
	                			System.out.println("Record Deleted Successfully...");
	                			System.out.println("Sorry ...");
	                			System.out.println("Patient is no more");
	                		}
	                		else
	                		{
	                			System.out.println("Record not deleted...");	                			
	                		}
	                		
	                	}
	                	catch(Exception e)
	                	{
	                		e.printStackTrace();
	                	}
	                	
	                	System.out.println();
	                	
	                }

	                case 6 -> 
	                {
	                    System.out.println("Thank You....");
	                    System.exit(0);
	                }

	                default -> System.out.println("Invalid choice. Try again.");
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
		
		jdbcApp4 app4 = new jdbcApp4();
		app4.patientOperation();
		

	}

}
