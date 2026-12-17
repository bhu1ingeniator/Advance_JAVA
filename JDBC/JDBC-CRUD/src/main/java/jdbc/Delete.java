package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {
	
public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/studentdata";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("delete from student where id=105");
		
		statement.execute();
		System.out.println("Data deleted");
		
		connection.close();

}
}
