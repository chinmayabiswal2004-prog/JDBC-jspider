package practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Driver{
	public static  String url="jdbc:postgresql://localhost:5432/school";
	public static String user="postgres";
	public static String pswd="123";
	public static void main(String[] args) throws SQLException {
		//step 1 load and register driver software
		try {
			Class.forName("org.postgresql.Driver");//fully qualified path
			System.out.println("driver loaded");
			//step 2 establishing connection
			Connection connection=DriverManager.getConnection(url,user,pswd);
			System.out.println("connection established");
			//step 3 create statement
			Statement statement=connection.createStatement();
			System.out.println("statement created");
			String sql="insert into student values(143,'Test10',22)";
			//step 3 execute query
			statement.execute(sql);
			System.out.println("statement executed");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}