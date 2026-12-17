package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class fetchById {
	
	public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/studentdata";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement = connection.prepareStatement("select * from student where id=102");
		
		ResultSet res = statement.executeQuery();
		res.next();
		System.out.println(res.getInt(1));
		System.out.println(res.getString(2));
		System.out.println(res.getString(3));
		System.out.println(res.getLong(4));
		
		System.out.println("Data fetched");
		connection.close();
		
		
	}

}
