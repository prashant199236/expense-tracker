package exptracker;
import java.sql.*;
public class DBConnection 
{

	public static void main(String[] args) 
	{
	  try 
	  {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/expense_tracker?useSSL=false","root","Root@123");
		  System.out.println("the connection established Successfully...");
		  
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }

	}
	}
