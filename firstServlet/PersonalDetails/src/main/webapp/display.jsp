<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
        <body>
        	<%

        	String name = request.getParameter("name");
            String age = request.getParameter("age");
            String mobile = request.getParameter("mobile");
            String email = request.getParameter("email");
            String dept = request.getParameter("dept");
            String salary = request.getParameter("salary");
            String designation = request.getParameter("desg");
            String Exp = request.getParameter("exp");
            String date = request.getParameter("date");
            
            
            
            
            out.println("Name : "+name+"<br><br>");
            out.println("Age  : "+age+"<br><br>");
            out.println("mobile No : "+mobile+"<br><br>");
            out.println("Email : "+email+"<br><br>");
            out.println("Department : "+dept+"<br><br>");
            out.println("Salary : "+salary+"<br><br>");
            out.println("Designation : "+designation+"<br><br>");
            out.println("Exprience : "+Exp+"<br><br>");
            out.println("Joining Date : "+date+"<br><br>");
        
        	
        	
        	%>


        </body>
</html>