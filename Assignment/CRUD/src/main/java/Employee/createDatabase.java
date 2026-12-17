package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class createDatabase {

  public static void main(String[] args) throws Exception {
	
	  String url = "jdbc:postgresql://localhost:5432/";
	  String username = "postgres";
	  String password = "root";
	  
	  Class.forName("org.postgresql.Driver");
	  
	  Connection connection = DriverManager.getConnection(url,username,password);
	  
	  PreparedStatement statement = connection.prepareStatement("create database employee");
	  
	    statement.execute();
	    
		System.out.println("table created");
		
		
		connection.close();
	  
}
}
