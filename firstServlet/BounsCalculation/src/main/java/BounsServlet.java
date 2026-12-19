import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/EB")
public class BounsServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		 PrintWriter pw = res.getWriter();
		 res.setContentType("text/html");
		 
		 String name = req.getParameter("name");
		 String id = req.getParameter("id");
		 double salary = Double.parseDouble(req.getParameter("salary"));
		 double percent = Double.parseDouble(req.getParameter("per"));
		 
		 double bouns = (salary* percent)/100;
		 
		 pw.print("<b>Employee Bouns Details </b><br><br>");
		 
		 pw.print("Employee Name :"+name+"<br><br>");
		 pw.print("Employee Id : "+id+"<br><br>");
		 pw.print("Bouns Amount :"+bouns+"<br><br>");
		
		
	}

}
