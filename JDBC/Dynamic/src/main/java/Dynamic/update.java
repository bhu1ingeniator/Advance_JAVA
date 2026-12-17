package Dynamic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class update {
	
public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/emp_data";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Scanner scanner = new Scanner(System.in);
		Connection connection = DriverManager.getConnection(url, username, password);
//		PreparedStatement statement = connection.prepareStatement("update emp_detls set name=? where id=?");
//		System.out.println("Enter the updated name:");
//		statement.setString(1, scanner.next());
//		System.out.println("Enter the id:");
//		statement.setInt(2, scanner.nextInt());
		
		
//		statement.executeUpdate();
//		System.out.println("data updated");
//		statement.close();
		
//***********************************************************************************************


		PreparedStatement statement = connection.prepareStatement("delete from emp_detls where id=?");
		System.out.println("enter the id:");
		statement.setInt(1, scanner.nextInt());
		
		statement.execute();
		
		System.out.println("data deleted");
		
		statement.close();
		
}

}
