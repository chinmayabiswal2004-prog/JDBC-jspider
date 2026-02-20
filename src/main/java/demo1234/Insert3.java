package demo1234;
	import java.sql.Connection;
	import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

	public class Insert3{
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
			String sql="INSERT into student values(?,?,?)";
			PreparedStatement pstm=connection.prepareStatement(sql);
			
			pstm.setInt(1,201);
			pstm.setString(2,"abir lala");
			pstm.setInt(3,21);
			pstm.addBatch();
			pstm.setInt(1, 202);
			pstm.setString(2, "lalu yadav");
			pstm.setInt(3, 23);
			pstm.addBatch();
			System.out.println("prepared statement created");
			//4th step
			int []executeBatch=pstm.executeBatch();
			for(int i=0;i<executeBatch.length;i++) {
				System.out.println(executeBatch[i]);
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



