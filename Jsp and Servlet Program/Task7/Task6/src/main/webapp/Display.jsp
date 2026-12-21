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
      String id = request.getParameter("id");
      String price = request.getParameter("price");
      String Quntity = request.getParameter("qt");
      
      out.println("Product Name : "+name+"<br><br>");
      out.println("Product Id : "+id+"<br><br>");
      out.println("Product Price : "+price+"<br><br>");
      out.println("Product Quantity : "+Quntity+"<br><br>");
      
      %>

      </body>
</html>