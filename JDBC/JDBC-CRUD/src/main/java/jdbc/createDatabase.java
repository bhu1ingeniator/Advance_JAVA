package jdbc;

import java.sql.*;
public class createDatabase {

	public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("create database studentData");
		
		statement.execute();
		System.out.println("Database created");
		
		statement.close();
		
				

	}

}
