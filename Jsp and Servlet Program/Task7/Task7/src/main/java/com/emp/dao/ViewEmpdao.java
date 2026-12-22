package com.emp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.javaBean.*;

public class ViewEmpdao 
{
	
	public ArrayList<EmpBean> al = new ArrayList<EmpBean>();
	
	public ArrayList<EmpBean> retriveData()
	{
	try
	{
		Connection conn = DBConnect.getCon();
		PreparedStatement  pstmt = conn.prepareStatement("Select * from Employee");
		
		ResultSet rs=pstmt.executeQuery();
		
		while(rs.next())
		{
			EmpBean eb = new EmpBean();
			
			eb.setEmpid(rs.getString(1));
			eb.setEmpfname(rs.getString(2));
			eb.setEmplname(rs.getString(3));
			eb.setEmpSala(rs.getInt(4));
			eb.setEmpAdd(rs.getString(5));
			
			al.add(eb);
		}
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	 return al;
	}
}
