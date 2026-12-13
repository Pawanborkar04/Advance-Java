package com.pack1;

import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class RowSetApp7 
{
	
	String driver = "oracle.jdbc.OracleDriver";
	String dbname = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname  = "Batch60";
	String  pwd   = "123";
	
	public void method()
	{
		try
		{
			
			RowSetFactory rsf = RowSetProvider.newFactory();
		           JdbcRowSet jrs = rsf.createJdbcRowSet();
		           jrs.setUrl(dbname);
		           jrs.setUsername(uname);
		           jrs.setPassword(pwd);
		           
		           jrs.setCommand("Select * from Employee");
		           jrs.execute();
		           
		           jrs.beforeFirst();
					  while(jrs.next())
					  {
						  System.out.println(jrs.getString(1)+"  "+jrs.getString(2)+"  "+jrs.getInt(4));
					  }
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		
		RowSetApp7 App7 = new RowSetApp7();
		App7.method();
		

	}

}
