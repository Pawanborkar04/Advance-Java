package Percentage;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class CalculatePercentage extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		
		res.setContentType("text/html");
		PrintWriter pw =res.getWriter();
		
		String Stdname =req.getParameter("name");
		Integer Sub1 = Integer.parseInt(req.getParameter("s1"));
		Integer Sub2 = Integer.parseInt(req.getParameter("s2"));
		Integer Sub3 = Integer.parseInt(req.getParameter("s3"));
		
		
		pw.print("Student Data");
		pw.print("Student Name is : "+Stdname+"<br><br>");
		pw.print("Student Average after calculating <br><br>");
		pw.print("Subject 1 :"+Sub1+"<br><br>");
		pw.print("Subject 2 :"+Sub2+"<br><br>");
		pw.print("Subject 3 :"+Sub3+"<br><br>");
		
		
		double avg = (Sub1+Sub2+Sub3)/3;
		
		pw.print("Average :"+avg+"<br><br>");

		if(avg>=90 || avg<=100)
		{
			pw.print("Grade : A"+"<br><br>");
		}
		else if(avg>=65 || avg <=89)
		{
			pw.print("Grade : B"+"<br><br>");
		}
		else if(avg>=35 || avg<=64)
		{
			pw.print("Grade : C"+"<br><br>");
		}
		else
		{
			pw.print("Fail...."+"<br><br>");
		}
		
	}

}

