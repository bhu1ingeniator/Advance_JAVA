package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Insert {

	public static void main(String[] args) throws Exception {
		
		String url ="jdbc:postgresql://localhost:5432/studentdata";
		String username = "postgres";
		String password = "root";
		
		Class.forName("org.postgresql.Driver");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		
		PreparedStatement statement1 = connection.prepareStatement("insert into student values(101,'bhuvan','Mysore',1234567865)");
		PreparedStatement statement2 = connection.prepareStatement("insert into student values(102,'emanuel','Banglore',1228778653)");
		PreparedStatement statement3 = connection.prepareStatement("insert into student values(103,'hemanth','Manglore',1234566543)");
		PreparedStatement statement4 = connection.prepareStatement("insert into student values(104,'charan','Mandya',1234598346)");
		PreparedStatement statement5 = connection.prepareStatement("insert into student values(105,'jeevan','Mysore',1234587723)");
		
		
		statement1.execute();
		statement2.execute();
		statement3.execute();
		statement4.execute();
		statement5.execute();
		
		
		System.out.println("Data inserted");
		
		
		statement1.close();
		statement2.close();
		statement3.close();
		statement4.close();
		statement5.close();
		
		connection.close();
		
		
		
	}
}
