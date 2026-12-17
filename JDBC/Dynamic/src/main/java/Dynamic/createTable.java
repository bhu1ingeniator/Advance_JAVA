package Dynamic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class createTable {

public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/emp_data";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		PreparedStatement statement = connection.prepareStatement("create table emp_detls(id integer primary key, name varchar(20), address varchar(40))");
		
		statement.execute();
		System.out.println("Table created");
		statement.close();
}
}
