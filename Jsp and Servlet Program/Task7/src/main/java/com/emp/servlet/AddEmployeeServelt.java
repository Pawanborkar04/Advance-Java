package com.emp.servlet;

import java.beans.JavaBean;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.annotation.Annotation;
import javax.management.RuntimeErrorException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.dao.AddEmpDao;
import com.javaBean.EmpBean;

@WebServlet("/ead")
public class AddEmployeeServelt extends HttpServlet
{
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		
		EmpBean bean = new EmpBean();
		bean.setEmpid(req.getParameter("id"));
		bean.setEmpfname(req.getParameter("fn"));
		bean.setEmplname(req.getParameter("ls"));
		bean.setEmpSala(Integer.parseInt(req.getParameter("sal")));
		bean.setEmpAdd(req.getParameter("add"));
		
		int rowcount = new AddEmpDao().addEmployee(bean);
		
		res.setContentType("text/html");
		PrintWriter pw= res.getWriter();
		
		if(rowcount==1)
		{
			pw.println("<h2> Employee data inserted SuccessFully</h2>");
			System.out.println("Data Inserted SuccessFully");
		}
		else if(rowcount==0)
		{
			throw new RuntimeException("Data Not Inserted");
		}
		else
		{
			pw.print("<h2> Inserted Failed </h2>");
		}
		
		pw.print("<a href='index.html'>home</a>");
		
	}

}
