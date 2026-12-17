package Dynamic;

import java.sql.*;
public class CreateDatabase {
	
	public static void main(String[] args) throws Exception {
		
		
		String url ="jdbc:postgresql://localhost:5432/";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		//Database creation
		PreparedStatement statement = connection.prepareStatement("create database emp_data");
		
		statement.execute();
		System.out.println("database created");
		connection.close();
		
		
		
	}
	
	

}
