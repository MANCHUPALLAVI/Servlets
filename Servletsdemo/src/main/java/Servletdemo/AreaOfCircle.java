/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/submit") //XML Implementation
public class AreaOfCircle extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int r = Integer.parseInt(req.getParameter("radius"));
		ServletConfig config = getServletConfig();
		double pii = (Double.parseDouble(config.getInitParameter("pi")));
		double res = pii*r*r;
		System.out.println(res);
		resp.getWriter().print("<h1> The area of CIRCLE is"+res+" ");		
	}	
}*/



package Servletdemo;
import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/submit")
public class AreaOfCircle extends HttpServlet
{
	
	/*@Override
	public void init(ServletConfig config) throws ServletException 
	{
		getServletContext().setAttribute("USER", "Pallavi");
		//custom object
	}*/

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int r = Integer.parseInt(req.getParameter("radius"));
		ServletContext context = req.getServletContext();
		System.out.println(r);
		resp.getWriter().print("<h1> The area of CIRCLE is"+r+" ");		
	}	
}

