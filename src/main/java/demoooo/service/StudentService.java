package demoooo.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import demoooo.entity.Student;



public class StudentService {
	private static final String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
	public static Connection connection;
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			try {
				connection=DriverManager.getConnection(url);
			} catch (SQLException e) {
		
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
	}
	public int save(Student st) {
		
		int res=0;
		String sql="INSERT into student values(?,?,?)";
		try {
		PreparedStatement pstm=connection.prepareStatement(sql);
		
		pstm.setInt(1,st.getId());
		pstm.setString(2, st.getName());
		pstm.setInt(3, st.getAge());
		
		res=pstm.executeUpdate();
		
		}catch(SQLException e){
			e.printStackTrace();
			
		}
		return res;
	}

	public int Delete(int idd) {
		String sql="DELETE from student where id=?";
		//Statement statement =connection.createStatement();
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
		
		
	}
	
	public int update(Student student) {
		int res=0;
		String sql="UPDATE student set age=?,name=? where id=?";
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			
			pstm.setInt(1, student.getAge());
			pstm.setString(2, student.getName());
			pstm.setInt(3,student.getId());
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		}
		return res;
		
		
	
	}
	public List<Student> fetchAll(){
		List<Student> list=new ArrayList<Student>();
		String sql="SELECT * from student";
		try {
			
			
			Statement stm=connection.createStatement();
			
			ResultSet resultSet =stm.executeQuery(sql);
			while (resultSet.next()) {
				list.add(new Student(resultSet.getInt(1),
						resultSet.getString(2),
						resultSet.getInt(3)));
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	
}




