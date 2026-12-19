import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/si")
public class Simpleiiter extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String Cname = req.getParameter("name");
		Double pamt = Double.parseDouble(req.getParameter("pamt"));
		Double RI = Double.parseDouble(req.getParameter("IRamt"));
		Double time = Double.parseDouble(req.getParameter("tm"));
		
		double SI = (pamt*RI*time)/100;
		pw.print("<h1><b>Interest Details </b></h1><br><br>");
		pw.print("Customer Name : "+Cname+"<br><br>");
		pw.print("Simple Interest : "+SI+"<br><br>");
		
		
		
	}
	
	

}
