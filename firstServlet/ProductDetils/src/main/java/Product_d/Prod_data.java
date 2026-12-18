package Product_d;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs1")
public class Prod_data extends GenericServlet
{
public void service(ServletRequest req1, ServletResponse res1) throws ServletException, IOException {
		
		
	     res1.setContentType("text/html");
	     PrintWriter pw = res1.getWriter();
	     
	     
		String Pname=req1.getParameter("pname");
		String pid= req1.getParameter("pid");
		Integer pqt = Integer.parseInt(req1.getParameter("pqt"));
		Integer pricee = Integer.parseInt(req1.getParameter("price"));
		
		if(pqt<=5)
		{
			double price=pricee*1.1;
			pw.print("Product name :"+Pname+"<br><br>");
			pw.print("Product id :"+pid+"<br><br>");
			pw.print("Product Quantity :"+pqt+"<br><br>");
			pw.print("Product Price :"+price+"<br><br>");
		}
		else
		{
			pw.print("Product name :"+Pname+"<br><br>");
			pw.print("Product id :"+pid+"<br><br>");
			pw.print("Product Quantity :"+pqt+"<br><br>");
			
		}
			
		}	
		
}



