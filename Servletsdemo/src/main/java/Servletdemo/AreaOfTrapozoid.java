package Servletdemo;

import java.io.IOException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/submit") //XML Implementation
public class AreaOfTrapozoid extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int a = Integer.parseInt(req.getParameter("a"));
		int b = Integer.parseInt(req.getParameter("b"));
		int height = Integer.parseInt(req.getParameter("height"));
		ServletConfig config = getServletConfig();
		double cons = (Double.parseDouble(config.getInitParameter("cons")));
		double res = cons*(a+b)*height;
		System.out.println(res);
		resp.getWriter().print("<h1> The area of TRAPOZOID is"+res+" ");		
	}
}