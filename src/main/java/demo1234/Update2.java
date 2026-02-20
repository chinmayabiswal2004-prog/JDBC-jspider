package demo1234;
	import java.sql.Connection;
	import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

	public class Update2{
		private static String url="jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	public static void main(String[] args){
		//step1
		try {
			Class.forName("org.postgresql.Driver");//fully qualified path
			System.out.println("driver loaded and registered");
			//step 2
			Connection connection=DriverManager.getConnection(url);
			System.out.println("connection established");
			//3rd step
			String sql="UPDATE student set name=? where id=?";
			PreparedStatement pstm=connection.prepareStatement(sql);
			
			pstm.setString(1,"abir2");
			pstm.setInt(2,905);
			System.out.println("prepared statement created");
			//4th step
			int res=pstm.executeUpdate();
			if(res!=0) {
				System.out.println("statement got updated");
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



