package jdbcbasic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class createTable {
	public static void main(String[] args)  {
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbccrud", "postgres","root");
			Statement statement = connection.createStatement();
			boolean res = statement.execute("create table Student(id integer primary key, name character varying not null,age not null");
			System.out.println(res);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
