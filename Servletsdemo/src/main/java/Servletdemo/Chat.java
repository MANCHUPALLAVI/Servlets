/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chat")
public class Chat extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		ServletContext context = req.getServletContext();
		String clientname = context.getInitParameter("clientname");
		System.out.println(clientname);
	}
}*/


/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chat")
public class Chat extends HttpServlet
{
	static String user;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Cookie[] cookie = req.getCookies();
		for(Cookie Cookie : cookie)
		{
			System.out.println(Cookie.getName()+" "+Cookie.getValue());
			if(Cookie.getValue().equals("pallavi"))
			{
				resp.getWriter().print("<h1>Pavani</h1>");
				resp.getWriter().print("<h1>Keerthi</h1>");	
			}
			else
			{
				resp.getWriter().print("<h1> Session got expired</h1>");
			}
		}
	}
}*/



/*package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chat")
public class Chat extends HttpServlet
{
	static String user;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		Cookie[] cookie = req.getCookies();
		for(Cookie Cookie : cookie)
		{
			System.out.println(Cookie.getName()+" "+Cookie.getValue());
			user = Cookie.getValue();
			if(user.equals("pallavi"))
			{
				break;
			}
		}
		if(user.equals("pallavi"))
		{
			resp.getWriter().print("<h1>Pallavi</h1>");
		}
		else
		{
			resp.getWriter().print("<h1>Session got Expired</h1>");
		}
	}
}*/


package Servletdemo;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/chat")//+sessionID
public class Chat extends HttpServlet
{
	static String user;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	{
		HttpSession session = req.getSession();
		String user = (String) session.getAttribute("user");
		if(user.equals("pallavi"))
		{
			resp.getWriter().print("<h1>Lakshmi</h1>");
			resp.getWriter().print("<h1>Pavani</h1>");
		}
		else
		{
			resp.getWriter().print("<h1>Session Got Expired</h1>");
		}
	}
}



