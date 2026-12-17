package firstServlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/display")
public class psData extends GenericServlet 
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
	
		
		
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        
		String Name = req.getParameter("name");
		String Age = req.getParameter("age");
		String Mobile = req.getParameter("mobile");
		String Email = req.getParameter("email");
		String Department = req.getParameter("department");
		String salary = req.getParameter("salary");
		String City = req.getParameter("city");
		String Designation = req.getParameter("designation");
		String Experience = req.getParameter("exprience");
		String Join_Date = req.getParameter("joiningDate");
		
		
		
		
		
	
	
		        

		        pw.println("<html><body>");
		        pw.println("<h2>");
		        pw.println("Name-" + Name + "<br>");
		        pw.println("Age-" + Age + "<br>");
		        pw.println("Mobile-" + Mobile + "<br>");
		        pw.println("Email-" + Email + "<br>");
		        pw.println("Department-" + Department + "<br>");
		        pw.println("Salary-" + salary + "<br>");
		        pw.println("City-" + City + "<br>");
		        pw.println("Designation-" + Designation + "<br>");
		        pw.println("Experience-" + Experience + "<br>");
		        pw.println("Joining Date-" + Join_Date);
		        pw.println("</h2>");
		        pw.println("</body></html>");
		
		
	}

}
