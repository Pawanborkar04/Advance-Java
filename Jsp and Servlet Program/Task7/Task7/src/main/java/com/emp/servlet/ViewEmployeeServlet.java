package com.emp.servlet;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.emp.dao.ViewEmpdao;
import com.javaBean.EmpBean;


@WebServlet("/view")
public class ViewEmployeeServlet extends HttpServlet
{

	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException 
	{
		 ArrayList<EmpBean> al = new ViewEmpdao().retriveData();
				 req.setAttribute("list", al);
				 req.getRequestDispatcher("ViewEmployee.jsp").forward(req, res);

	}
}
