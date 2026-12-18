
package Product_d;


import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/fs")
public class Prod_login extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		 res.setContentType("text/html");
		 PrintWriter pw = res.getWriter();
	        
	        
	     String Uname = req.getParameter("uname");
	     String Upwd = req.getParameter("pwd");
	     
	     if(Uname.equals("Pawan")||Upwd.equals("Java"))
	     {
	    	 pw.println("<h1>Welcome :"+Uname+"</h1><br><br>");
	    	 pw.print("<h1>You did this task</h1>");
	     }
	     
	     else
	     {
	    	 pw.print("<h1>Welcome :"+Uname+"</h1><br><br>");
	    	 pw.print("Invalide Username and password");
	     }
		
	}

} 