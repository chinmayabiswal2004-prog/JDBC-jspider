package demo1234;
	import java.sql.Connection;
	import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

	public class Insert {
		private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
		/*private static String user="postgres";
		private static String pswd="123";*/
	public static void main(String[] args){
		//step1
		try {
			Class.forName("org.postgresql.Driver");//fully qualified path
			System.out.println("driver loaded and registered");
			//step 2
			Connection connection=DriverManager.getConnection(url);
			System.out.println("connection established");
			//3rd step
			String sql="INSERT into student values (?,?,?)";
			PreparedStatement pstm=connection.prepareStatement(sql);
			System.out.println("prepared statement created");
			pstm.setInt(1,905);
			pstm.setString(2,"amit2");
			pstm.setInt(3,21);
			//4th step
			int res=pstm.executeUpdate();
			if(res!=0) {
				System.out.println("statement got inserted");
			}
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



