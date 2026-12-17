package Dynamic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class insert {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/emp_data";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Scanner scanner = new Scanner(System.in);
		Connection connection = DriverManager.getConnection(url, username, password);
		PreparedStatement statement = connection.prepareStatement("insert into emp_detls values(?,?,?)");
		System.out.println("Enter the id:");
		statement.setInt(1, scanner.nextInt());
		System.out.println("Enter the name:");
		statement.setString(2, scanner.next());
		System.out.println("Enter the address:");
		statement.setString(3, scanner.next());
		
		
		statement.execute();
		System.out.println("data inserted");
		statement.close();
}
}
