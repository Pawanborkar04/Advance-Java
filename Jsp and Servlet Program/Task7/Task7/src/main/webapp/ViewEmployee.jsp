<%@page import="java.util.Iterator"%>
<%@page import="com.javaBean.EmpBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
      <body>
      	<center>
      			<h1>
      			<%
      					ArrayList<EmpBean> al = (ArrayList<EmpBean>)request.getAttribute("list");
      			        if(al.size()==0)
      			        {
      			        	out.println("Employee Data Not Found !!!");
      			        	
      			        }
      			        else
      			        {
      			        	Iterator<EmpBean> itr = al.iterator();
      			        	while(itr.hasNext())
      			        	{
      			        		EmpBean eb = itr.next();
      			        		out.println(eb.getEmpid()+"  "+eb.getEmpfname()+" "+eb.getEmplname()+"  "
      			        				+eb.getEmpSala()+"    "+eb.getEmpAdd()+" <br>");
      			        	}
      			        }

      				%>
      			</h1>
      			
      			<jsp:include page="index.html"/>

      </body>
</html>