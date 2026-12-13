package com.pack1;
import java.util.*;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class jdbcApp5 
{
	
	static Scanner sc =new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "Batch60";
	static String pwd= "123";
	
	
	public Connection conn()
	{
		Connection conn = null;
		try
		{
			Class.forName(driver);
			conn=DriverManager.getConnection(dburl,uname,pwd);
			
		}
		catch(Exception e)
		{
		   e.printStackTrace();	
		}
		
		return conn;
	}
	
	
	
	public void Menu()
	{
		Connection conn = conn();
		try
		{
		 PreparedStatement pstmt1 = conn.prepareStatement("insert into Librery values (?,?,?,?,?)");
		 PreparedStatement pstmt2 = conn.prepareStatement("select * from Librery where Bookid=?");
		 PreparedStatement pstmt3 = conn.prepareStatement("delete from Librery where Bookid=?");
		 PreparedStatement pstmt4 = conn.prepareStatement("select * from Librery");
		 
		 while(true)
		 {
			 System.out.println("1. Insert Data into table ");
			 System.out.println("2. Retriving Data into table");
			 System.out.println("3. Deleteing Data into table");
			 System.out.println("4. Display the Result ");
			 System.out.println("5. Exit");
			
			 System.out.println("Enter Your Choice : ");
			 int choice =sc.nextInt();
			 
			 switch(choice)
			 {
			 case 1->
			 {
				 System.out.println("Insert the data into Table :"); 
				 System.out.println("Enter Book Id :");
				 int bid = sc.nextInt();
				 sc.nextLine();
				 
				 System.out.println("Enter Book Name :");
				 String bname = sc.nextLine();
				 
				 
				 System.out.println("Enter Author Name :");
				 String Aname = sc.nextLine();
				 
				 
				 System.out.println("Enter Genere Name");
				 String genere = sc.nextLine();
				 
				 
				 System.out.println("Enter Book Cost :");
				 Double bcost = sc.nextDouble();
				 
				 pstmt1.setInt(1,bid);
				 pstmt1.setString(2, bname);
				 pstmt1.setString(3, Aname);
				 pstmt1.setString(4,genere);
				 pstmt1.setDouble(5, bcost);
				 
				  int RowCount  = pstmt1.executeUpdate();
				  
				  if(RowCount == 1)
				  {
					  System.out.println("Data Inserted...");						  
				  }
				  else
				  {
					  System.out.println("Data Not Inserted...");
					  System.out.println("Try Again...");					  
				  } 				 
			 }
			 
			 case 2->
			 {
				
				 System.out.println("Retrive Data ");
				 
				 System.out.println("Enter Book id :");
				 int id = sc.nextInt();
				 
				 pstmt2.setInt(1, id);
				 
				  ResultSet rs  = pstmt2.executeQuery();
				  
				  rs.next();
				  
				  
				  System.err.println(rs.getInt(1)+"   "+
						   rs.getString(2)+"   "+
							rs.getString(3)+"   "+
						    rs.getString(4)+"   "+
							rs.getInt(5));
				  
				 
			 }
			 
			 case 3->
			 {
				 
				 System.out.println("Delete Book");
				 
				 try
				 {
					 
					 System.out.println("Enter Book id :");
					 int bid = sc.nextInt();
					 
					 pstmt3.setInt(1,bid);
					 
					int RowCount = pstmt3.executeUpdate();	
					
					if(RowCount==1)
					{
						System.out.println("Record  Deleted SuccessFully...");
					}
					else
					{
						System.out.println("Record Deletion Failed..");
					}				

				 }
				 catch(Exception e)
				 {
					 e.printStackTrace();
				 }
				 
			  }
			 
			 case 4 ->
			 {
				    Connection con =conn();
					ResultSet rs  = pstmt2.executeQuery();
					
					while(rs.next())
					{
						System.err.println(rs.getInt(1)+"   "+
										   rs.getString(2)+"   "+
											rs.getString(3)+"   "+
										    rs.getString(4)+"   "+
											rs.getInt(5));
					}		 
				 
			 }
			 
			 case 5 ->
			 {
				 System.out.println("Thank You....");
				 System.exit(0);
			 }
			 
			 default -> System.out.println("Invalide Choice");
			 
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
		
		jdbcApp5 App5 = new jdbcApp5();
		
		App5.Menu();

		
		
	}

}
