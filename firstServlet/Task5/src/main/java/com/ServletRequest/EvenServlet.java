package com.ServletRequest;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/es")
public class EvenServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		
		
		PrintWriter pw =res.getWriter();
		   
		 res.setContentType("text/html");
		
		
		String  data = req.getParameter("num");
		int x = Integer.parseInt(data);
		
		if(x%2==0)
		{
			pw.print("<center><h1>");
			pw.print("It is Even Number :"+x+"<br><br>");	
		}
		else
		{
			pw.print("<center><h1>");
			pw.print("It is Even Not Number :"+x+"<br><br>");
			
		}

		req.getRequestDispatcher("index.html").include(req, res);
		
	}

}
