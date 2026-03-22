package Servletdemo;

import java.io.IOException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/submit") //XML Implementation
public class AreaOfTriangle extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int  b = Integer.parseInt(req.getParameter("base"));
		int  h = Integer.parseInt(req.getParameter("height"));
		ServletConfig config = getServletConfig();
		double cons = (Double.parseDouble(config.getInitParameter("cons")));
		double res = cons*b*h;
		System.out.println(res);
		resp.getWriter().print("<h1> The area of TRIANGLE is"+res+" ");		
	}

}
