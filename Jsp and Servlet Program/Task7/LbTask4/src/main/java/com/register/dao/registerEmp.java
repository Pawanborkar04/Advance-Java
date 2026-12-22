package com.register.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.register.bean.registerBean;

public class registerEmp 
{
	public int addEmployee(registerBean emp)
	{
		int rowCount = 0;
		
		
		try
		{
			
		Connection conn = DBConnect.getCon();
		PreparedStatement pstmt	= conn.prepareStatement("insert into emp01 values(?,?,?,?,?)");	
		pstmt.setString(1,emp.getName());
		pstmt.setString(2,emp.getEmail());
		pstmt.setString(3,emp.getPassword());
		pstmt.setString(4,emp.getMobile());
		pstmt.setString(5,emp.getAddess());
		
		rowCount  = pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return rowCount;
	}

}
