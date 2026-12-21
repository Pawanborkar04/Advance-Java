package com.emp.dao;

import java.beans.JavaBean;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.javaBean.*;

public class AddEmpDao 
{
	public int addEmployee(EmpBean eb)
	{
		int rowCount = 0;
		
		try
		{
			
			Connection conn =  DBConnect.getCon();
			PreparedStatement pstmt = conn.prepareStatement("insert into employee values(?,?,?,?,?)");
			
			pstmt.setString(1, eb.getEmpid());
			pstmt.setString(2, eb.getEmpfname());
			pstmt.setString(3, eb.getEmplname());
			pstmt.setInt(4, eb.getEmpSala());
			pstmt.setString(5, eb.getEmpAdd());
			
			rowCount = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return rowCount;
	}

}
