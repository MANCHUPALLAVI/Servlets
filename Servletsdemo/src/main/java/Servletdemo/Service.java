package Servletdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Service 
{
	//db logic
	private static Connection con;
	private static String url = "jdbc:postgresql:"+"//localhost:5432/school?user=postgres&password=123";
	static
	{
		try 
		{
			Class.forName("org.postgresql.Driver");
			con = DriverManager.getConnection(url);
			System.out.println("Connected");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	public void save()
	{
		
	}
	public void update()
	{
		
	}
	public void delete()
	{
		
	}
}