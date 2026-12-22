package com.main;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.register.bean.registerBean;
import com.register.dao.registerEmp;


@WebServlet("/mg")
public class MainServlet extends HttpServlet
{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
		
		registerBean emp = new registerBean();
		emp.setName(req.getParameter("name"));
		emp.setEmail(req.getParameter("mail"));
		emp.setPassword(req.getParameter("pass"));
		emp.setMobile(req.getParameter("Mo"));
		emp.setAddess(req.getParameter("add"));
		
		int rowcount = new registerEmp().addEmployee(emp);
		
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		
		if(rowcount==0)
		{
			throw new RuntimeException("Data Not Inserted...");
		}
		else
		{
			
			req.setAttribute("msg","Employee record Inserted...");
			req.getRequestDispatcher("Addemp.jsp").forward(req, res);
			
		}
		
	}

}
