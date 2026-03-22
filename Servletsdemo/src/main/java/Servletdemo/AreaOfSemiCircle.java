package Servletdemo;

import java.io.IOException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/submit") //XML Implementation
public class AreaOfSemiCircle extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int r = Integer.parseInt(req.getParameter("radius"));
		ServletConfig config = getServletConfig();
		double pii = (Double.parseDouble(config.getInitParameter("pi")));
		double cons = (Double.parseDouble(config.getInitParameter("cons")));
		double res = cons*pii*r*r;
		System.out.println(res);
		resp.getWriter().print("<h1> The area of SEMI CIRCLE is"+res+" ");		
	}

}
