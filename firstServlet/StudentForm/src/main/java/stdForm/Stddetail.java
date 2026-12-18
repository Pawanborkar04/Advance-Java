package stdForm;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/std")
public class Stddetail extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		
		res.setContentType("text/html");
	    PrintWriter pw = res.getWriter();
		
		String name = req.getParameter("name");
		Integer age = Integer.parseInt(req.getParameter("age"));
		String mail =req.getParameter("email");
		 String gender  =req.getParameter("gender");
		 String course = req.getParameter("course");
		 String Studymode=req.getParameter("studyMode");
		 String city = req.getParameter("city");
		 
		 
		 pw.print("<h1><b> Student Details </b> </h1> <br><br>");
		 pw.print("Stduent Name : "+name +"<br><br>");
		 pw.print("Age : "+age+"<br><br>");
		 pw.print("Email : "+mail+"<br><br>");
		 pw.print("Gender : "+gender+"<br><br>");
		 pw.print("Course : "+course+"<br><br>");
		 pw.println("Study Mode : "+Studymode+"<br><br>");
		 pw.print("City :"+city);
		 

	}
	

}
