package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class update {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/studentdata";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("update student set name='Bhuvan' where id=101");
		
		statement.executeUpdate();
		
		System.out.println("Data updated");
		
		connection.close();
}
}

// WAP to perform all curd operation for the table employee