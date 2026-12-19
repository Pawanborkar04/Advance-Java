import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/rc")
public class Rectangleservlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String name = req.getParameter("name");
		double length = Double.parseDouble(req.getParameter("length"));
		double width = Double.parseDouble(req.getParameter("width"));
		
		double Area = length* width;
		
		pw.print("<h1><b> Area Of Rectanle </b></h1>");
		pw.print("<b>Area  : </b>"+Area);
		
		
		
		
		
	}

}
