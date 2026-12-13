
package com.pack1;

import java.sql.*;
import java.util.*;

public class jdbcApp2
{
    String driver = "oracle.jdbc.OracleDriver";
    String dburl = "jdbc:oracle:thin:@localhost:1521:FREE";
    String uname = "Batch60";
    String pwd = "123";

    public void method1()
    {
        try
        {
            Class.forName(driver);
            Connection_pull conn =DriverManager.getConnection(dburl, uname, pwd);
            System.out.println("Connected!!!");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
            Set<Employee> set = new HashSet<>();
            while(rs.next())
            {
                int id = rs.getInt(1);
                String fname = rs.getString(2);
                String lname = rs.getString(3);
                double salary = rs.getDouble(4);
                Employee emp = new Employee(id, fname, lname, salary);
                set.add(emp);
            }

            TreeSet<Employee> idAsc = new TreeSet<>(
                (s1, s2) -> Integer.compare(s1.id(), s2.id())
            );

            idAsc.addAll(set);

            System.out.println("\nID Ascending Order");
            idAsc.forEach(System.out::println);

            TreeSet<Employee> idDesc = new TreeSet<>((s1, s2) -> Integer.compare(s2.id(), s1.id()));

            idDesc.addAll(set);

            System.out.println("\nID Descending Order");
            idDesc.forEach(System.out::println);


 

            TreeSet<Employee> salAsc = new TreeSet<>(
                (s1, s2) -> Double.compare(s1.salary(), s2.salary())
            );

            salAsc.addAll(set);

            System.out.println("\nSalary Ascending Order");
            salAsc.forEach(System.out::println);


    

            TreeSet<Employee> salDesc = new TreeSet<>(
                (s1, s2) -> Double.compare(s2.salary(), s1.salary())
            );

            salDesc.addAll(set);

            System.out.println("\nSalary Descending Order");
            salDesc.forEach(System.out::println);


// 
//
//            TreeSet<Employee> nameAsc = new TreeSet<>(
//                (s1, s2) -> s1.fname().conameAsc.addAll(set);
//
//            System.out.println("\nName Ascending Order");
//            nameAsc.forEach(System.out::println);


  

            TreeSet<Employee> nameDesc = new TreeSet<>(
                (s1, s2) -> s2.fname().compareTo(s1.fname())
            );

            nameDesc.addAll(set);

            System.out.println("\nName Descending Order");
            nameDesc.forEach(System.out::println);


            rs.close();
            stmt.close();
            conn.close();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String args[])
    {
        jdbcApp2 obj = new jdbcApp2();
        obj.method1();
    }
}


record Employee(int id, String fname,
                String lname, double salary)
{
}
