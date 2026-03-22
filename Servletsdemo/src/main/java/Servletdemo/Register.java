/*package Servletdemo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		System.out.println(id+" "+name+" "+age);
		System.out.println("Hii Welcome to servlets");
	}
}*/


/*package Servletdemo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		System.out.println(id+" "+name+" "+age);
		System.out.println("Hii Welcome to servlets");
		
		//int res = 0;
		int res = 1;
		if(res > 0)
		{
			PrintWriter pr = resp.getWriter();
			pr.print("<h1> REGISTRATION COMPLETED</h1>");
		}
		else
		{
			PrintWriter pr = resp.getWriter();
			pr.print("<h1> REGISTRATION failed!! try again!!</h1>");	
		}
	}
}*/


/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		
		boolean flag = true; //assume data is saved
		//boolean flag = false; //data not saved
		if(flag)
		{
			//give login page
			RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			System.out.println("Data Not Saved!!");
			resp.getWriter().print("<h1>DATA NOT SAVED!!</h1>");	
		}
	}
}*/


/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		
		boolean flag = true; //assume data is saved
		//boolean flag = false; //data not saved
		if(flag)
		{
			//give login page
			RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			
			req.setAttribute("msg","REGISTRATION FAILED!!");
			//resp.getWriter().print("<h1>DATA NOT SAVED!!</h1>");	
			RequestDispatcher dispatcher = req.getRequestDispatcher("index.jsp");
			dispatcher.include(req, resp);
		}
	}
}*/



/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		
		//db logic 
		if(true)
		{
			resp.sendRedirect("login.jsp");
			
//			RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
//			dispatcher.forward(req, resp);
		}
	}
}*/



package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register") //XML Implementation
public class Register extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String id = req.getParameter("id");
		String name = req.getParameter("name");
		String age = req.getParameter("age");	
		
		//db logic 
		if(true)
		{
			RequestDispatcher dispatcher = req.getRequestDispatcher("demojsp2.jsp");
			dispatcher.forward(req, resp);
		}
	}
}