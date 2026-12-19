import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/fs")
public class FirstServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		String name = req.getParameter("uname");
		String mail = req.getParameter("umail");
		
//	System.out.println("Username :"+name);
//	System.out.println("Email :"+mail);
		
		
		pw.println("<Center><h1>");
		pw.println("<i>User Data </i><br>");
		pw.println("<i>User name :"+name+"</i><br>");
		pw.println("<i>user Eamil : "+mail+"</i><br.");
		pw.println("<Center><h1>");
		
		
	}
	

}
