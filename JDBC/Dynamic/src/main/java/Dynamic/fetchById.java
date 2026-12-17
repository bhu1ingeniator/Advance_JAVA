package Dynamic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class fetchById {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/emp_data";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Scanner scanner = new Scanner(System.in);
		Connection connection = DriverManager.getConnection(url, username, password);
		PreparedStatement statement = connection.prepareStatement("select * from emp_detls where id=?");
		System.out.println("Enter the id:");
		statement.setInt(1, scanner.nextInt());
		
		ResultSet res = statement.executeQuery();
		res.next();
		
		System.out.println("id="+res.getInt(1));
		System.out.println("name="+res.getString(2));
		System.out.println("address="+res.getString(3));
		
		
		statement.execute();
		System.out.println("data fetched");
		statement.close();
}
}
