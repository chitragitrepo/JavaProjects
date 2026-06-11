package org.doremon;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


//@WebServlet("/hello") --> this works when ur using external tomcat but now in this we are using the embedded tomcat
public class HelloServlet extends HttpServlet {

    public void service(HttpServletRequest request, HttpServletResponse response) throws IOException {
        System.out.println("In service method!!");
        response.getWriter().println("Hello World!!!!");

//        response.setContentType("text/html");
//        PrintWriter out = response.getWriter();
//        out.println("Helloo World!!!!!");


    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        System.out.println("In service");
//        res.setContentType("test/html");
//        PrintWriter out = res.getWriter();
//        out.println("heloo");

        res.getWriter().println("heloo");
    }
}
