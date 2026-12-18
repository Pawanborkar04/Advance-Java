package com.ServletRequest;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class FactorialServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		
		   PrintWriter pw =res.getWriter();
		   
		   res.setContentType("text/html");
		
		
		String  data = req.getParameter("num");
		int x = Integer.parseInt(data);
		int fact = 1;
		
		for(int i=1;i<=x;i++)
		{
			fact=fact*i;
		}
		
		pw.print("<center><h1>");
		pw.print("The Factorial is  : "+fact+"<br><br>");
		
		req.getRequestDispatcher("index.html").include(req, res);
		
	}

}
