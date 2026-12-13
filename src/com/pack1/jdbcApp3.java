package com.pack1;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

import javax.management.RuntimeErrorException;
public class jdbcApp3 
{
	
	Scanner sc = new Scanner(System.in);
	
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl ="jdbc:oracle:thin:@localhost:1521/FREE";
	static String uname="Batch60";
	static String pwd ="123";
	
    public static Connection getConn() 
    {
    	Connection conn= null;
    	try
    	{
    	  Class.forName(driver);
    	  conn=DriverManager.getConnection(DBurl,uname,pwd);
    	  
    	}
    	  catch(Exception e)
    	{
    		  e.printStackTrace();
    	}
		return conn;	  
    }
    
    public void method1() 
    {
    	Connection conn	= jdbcApp3.getConn();
    	try
		{
    		
    	Statement stmt = conn.createStatement();	
		ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
		while(rs.next())
        {
			System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4)+"  "+rs.getString(5));
        }
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
    	IO.println();
    }

    public void method2() {
        System.out.println("Inserting data into Employee Table");

        try {
            Connection conn = jdbcApp3.getConn();
            Statement stmt = conn.createStatement();

            System.out.println("Enter Employee Id : ");
            int id = sc.nextInt();
            sc.nextLine(); 

            System.out.println("Enter Employee efname : ");
            String efname = sc.nextLine();

            System.out.println("Enter Employee elname : ");
            String elname = sc.nextLine();

            System.out.println("Enter Employee Salary  : ");
            int salary = sc.nextInt();
            sc.nextLine(); 

            System.out.println("Enter Employee Address  : ");
            String Add = sc.nextLine();

            int rowCount = stmt.executeUpdate(
                    "insert into Employee values('" + id + "','" + efname + "','" + elname + "','" + salary + "','" + Add + "')");

            if (rowCount == 1) {
                System.out.println(id + " record inserted");
                System.out.println("Do you want to view the data (Y/N) :");
                String choiceInput = sc.nextLine().trim();

                if (!choiceInput.isEmpty()) {
                    char choice = choiceInput.charAt(0);
                    switch (choice) {
                        case 'y', 'Y' -> new jdbcApp3().method1();
                        case 'n', 'N' -> System.out.println("Thank you for Entering the data");
                        default -> System.out.println("Invalid Choice");
                    }
                } 
                else {
                    System.out.println("Invalid Choice");
                }
            } else {
                throw new RuntimeException("Data not inserted into Employee table");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate Employee id is not Allowed");
        } catch (Exception e) {
            e.printStackTrace();
        }
        IO.println();
    }
	
	
	public void method3()
	{
		Connection conn	= jdbcApp3.getConn();
		try
		{
		Statement stmt = conn.createStatement();
				
		int id = Integer.parseInt(IO.readln("Enter id for Retriving Specific data :"));		
		
		ResultSet rs = stmt.executeQuery("select * from Employee where='"+id+"'");
		
		if(rs.next())
		{
			new jdbcApp3.method1();
		}
		else
		{
			System.err.println("It is not available form table");
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		IO.println();
			
	}
	
	public void method4() 
	{
		
		Connection conn	= jdbcApp3.getConn();
		try
		{
		Statement stmt = conn.createStatement();
		int id = Integer.parseInt(IO.readln("Enter id for updating salary based on Employee id :")); 
		double salary = Double.parseDouble(IO.readln("Enter salary for Updation"));
		
		int rowcount = stmt.executeUpdate("update Employee set Esal='"+salary+"' where Eid ='"+id+"'");
		
		if(rowcount==1)
		{
			System.out.println("Record Updation Successfully!!");
		}
		else
		{
			System.out.println("Row not Affected");
		}		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		IO.println();
	}
	
	
	public void method5() 
	{
		Connection conn	= jdbcApp3.getConn();
		try
		{
		Statement stmt = conn.createStatement();
		int id = Integer.parseInt(IO.readln("Enter id for updating salary based on Employee id :")); 
		
		int rowcount = stmt.executeUpdate("delete from Employee where Eid='"+id+"'");
		
		if(rowcount==1)
		{
			System.out.println("Row Deleted Successfully!!!");
			IO.println();
		}
		else
		{
			System.out.println("Row not Affected ");
			IO.println();
		}		
		}
		catch(Exception e)
		{
			e.printStackTrace();			
		}
		IO.println();
	}
	
  public static void main(String[] args) 
  {
	  jdbcApp3 app3 = new jdbcApp3();	
	 while(true)
	 {
		System.out.println("1.Retrinving all the Data :");
		System.out.println("2.Insert the data into  table :");
		System.out.println("3.Retriving the Specific Data :");
		System.out.println("4.Update The Specfic data :");
		System.out.println("5.Delete the Specific Data :");
		System.out.println("6.Exit");
		
	
		int choice = Integer.parseInt(IO.readln("Enter your Choice :"));
		
	  try {
		  switch(choice)
		   {
			case 1 ->app3.method1();			
			case 2 ->app3.method2();
			case 3 ->app3.method3();
			case 4 ->app3.method4();
			case 5 ->app3.method5();
			case 6 ->System.exit(0);
		 	default -> IO.println("Invalide Choice :");
		    }
	  }
	  catch (Exception e) {
		System.out.println("Some Error occured.....");
	}
	 }	
  }
}
