/*package Servletdemo;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login") //XML Implementation
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		
		//db logic fetch db logic to check user and password exists in db or not.
		if("pallavi".equals(user) &&  "Pallavi@123".equals(pswd))
		{
			//give login page
			RequestDispatcher dispatcher = req.getRequestDispatcher("home.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			resp.getWriter().print("<h1>LOGIN FAILED!!</h1>");	
		}
	}
}*/



/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/login") //XML Implementation
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		//db logic fetch db logic to check user and password exists in db or not.
		
		ServletConfig config = getServletConfig();
		String companyname = config.getInitParameter("companyname");
		String devname = config.getInitParameter("devname");
		resp.getWriter().print("<h1> THE COMPANY NAME IS "+companyname+" ");
		resp.getWriter().print("<h1> THE DEVELOPER NAME IS "+devname+" ");
	}
}*/


/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		//db logic fetch db logic to check user and password exists in db or not.
		
		ServletContext context = req.getServletContext();
		String clientname = context.getInitParameter("clientname");
		String userss = (String)context.getAttribute("USER");
		String dbname = context.getInitParameter("user");
		System.out.println(clientname);
		System.out.println(dbname);
		
//		resp.getWriter().print("<h1> THE COMPANY NAME IS "+clientname+" ");
//		resp.getWriter().print("<h1> THE DB NAME IS "+dbname+" ");
		
		if("pallavi".equals(user) &&  "Pallavi@123".equals(pswd))
		{
			//give login page
			RequestDispatcher dispatcher = req.getRequestDispatcher("Chat.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			resp.getWriter().print("<h1>LOGIN FAILED!!</h1>");	
		}
	}
}*/


/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		//db logic fetch db logic to check user and password exists in db or not.
		
		if("pallavi".equals(user) &&  "Pallavi@123".equals(pswd))
		{
			//give login page
			Cookie cookie = new Cookie("user",user);
			resp.addCookie(cookie);
			RequestDispatcher dispatcher = req.getRequestDispatcher("Chat.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			resp.getWriter().print("<h1>LOGIN FAILED!!</h1>");	
		}
	}
}*/

/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		//db logic fetch db logic to check user and password exists in db or not.
		
		if("pallavi".equals(user) &&  "Pallavi@123".equals(pswd))
		{
			//give login page
			Cookie cookie = new Cookie("user",user);
			cookie.setMaxAge(8);
			resp.addCookie(cookie);
			RequestDispatcher dispatcher = req.getRequestDispatcher("Chat.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			resp.getWriter().print("<h1>LOGIN FAILED!!</h1>");	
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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class login extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		String user = req.getParameter("user");
		String pswd = req.getParameter("password");	
		//db logic fetch db logic to check user and password exists in db or not.
		
		if("pallavi".equals(user) &&  "Pallavi@123".equals(pswd))
		{
			//give login page
			HttpSession session = req.getSession();
			session.setAttribute("user",user);
			RequestDispatcher dispatcher = req.getRequestDispatcher("Chat.jsp");
			dispatcher.forward(req, resp);
		}
		else
		{
			resp.getWriter().print("<h1>LOGIN FAILED!!</h1>");	
		}
	}
}





