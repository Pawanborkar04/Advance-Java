package com.pack1;

import java.net.CacheRequest;

import javax.sql.RowSet;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

import java.util.Scanner;

public class jdbcApp7 
{
	
	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String username = "Batch60";
	static String pwd = "123";
	
	
	Scanner sc = new Scanner(System.in);
	
	public void meth1()
	{
		try
		{
			RowSetFactory rsf = RowSetProvider.newFactory();
			 JdbcRowSet jrs =rsf.createJdbcRowSet();
			  jrs.setUrl(DBurl);
			  jrs.setUsername(username);
			  jrs.setPassword(pwd);

			  jrs.setCommand("select * from Employee");
			  jrs.execute();
			  
			  jrs.afterLast();
			  while(jrs.previous())
			  {
				  System.out.println(jrs.getString(1)+"  "+jrs.getString(2)+"  "+jrs.getInt(4));
			  }
			  
			  System.out.println("============================================================");
			  
			  jrs.beforeFirst();
			  while(jrs.next())
			  {
				  System.out.println(jrs.getString(1)+"  "+jrs.getString(2)+"  "+jrs.getInt(4));
			  }
			  
			  System.out.println("=============================================================");
			  
			  
			  System.out.println("Specific data :");
			  
			  jrs.absolute(6);
			  System.out.println(jrs.getString(1)+"  "+jrs.getString(2)+"  "+jrs.getInt(4));
			  
		}		
		catch(Exception e)
		{
			e.printStackTrace();
		}		
	}
	
	public void method2()
	{
		
		try
		{
			RowSetFactory rsf = RowSetProvider.newFactory();
			CachedRowSet crs = rsf.createCachedRowSet();
			crs.setUrl(DBurl);
			crs.setUsername(username);
			crs.setPassword(pwd);
			
			System.out.println("Enter salary to update :");
			int sal = sc.nextInt();sc.nextLine();
			
			
			System.out.println("Enter id :");			
			String id  = sc.nextLine();
			
			
			
			crs.setCommand("SELECT EID, EFNAME, ESAL FROM EMPLOYEE");
			crs.execute();
			
			while(crs.next())
			{
				if(id.equals(crs.getString(1)))
				{
					
					crs.updateDouble("esal", sal);
					crs.updateRow();
					System.out.println(id+" Data Updated....");
					
					System.out.println("Do you want to see the records ( y / n ) :");
                    char choice = sc.nextLine().charAt(0);
		
	                 switch(choice)
	                 	{
	                	case 'Y', 'y' ->
	                	{
	                		System.out.println(crs.getString(2)+" "+crs.getDouble(3));
	                	}
	                	case 'N', 'n' ->
	                	{
	                		System.out.println("Thank you!!");
	                	}
	                	default -> System.out.println("Enter valid choice");
                        }

	            		}
	            	}	
	            	crs.acceptChanges();
	           }
	    catch(Exception e)
		{
			e.printStackTrace();
			
		}
	}
	


	public static void main(String[] args) 
	{
		
		jdbcApp7 app7 = new jdbcApp7();
		app7.meth1();
		app7.method2();
		
		

	}

}
