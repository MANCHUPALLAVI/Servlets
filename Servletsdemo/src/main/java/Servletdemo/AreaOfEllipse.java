package Servletdemo;
import java.io.IOException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/submit") //XML Implementation
public class AreaOfEllipse extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		int a = Integer.parseInt(req.getParameter("a"));
		int b = Integer.parseInt(req.getParameter("b"));
		ServletConfig config = getServletConfig();
		double pii = (Double.parseDouble(config.getInitParameter("pi")));
		double res = pii*a*b;
		System.out.println(res);
		resp.getWriter().print("<h1> The area of ELLIPSE is"+res+" ");		
	}
}
