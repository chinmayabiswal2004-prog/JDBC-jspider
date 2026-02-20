package demo1234;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Statement;

	public class Update {
		private static String url="jdbc:postgresql://localhost:5432/school";
		private static String user="postgres";
		private static String pswd="123";
	public static void main(String[] args){
		//step1
		try {
			Class.forName("org.postgresql.Driver");//fully qualified path
			System.out.println("driver loaded and registered");
			//step 2
			Connection connection=DriverManager.getConnection(url, user, pswd);
			System.out.println("connection established");
			//3rd step
			Statement statement=connection.createStatement();
			System.out.println("statement created");
			String sql="UPDATE student set age=19,name='amit' where id=101";
			//4th step
			statement.execute(sql);
			System.out.println("executed");
			//5th step
			connection.close();
			System.out.println("connection closed");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	}


