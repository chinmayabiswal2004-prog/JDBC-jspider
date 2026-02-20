package amit;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Service {
     private static String url = "jdbc:postgresql://localhost:5432/school?user=postgres&password=123";
    private static Connection connection;
    static {
        try {
            Class.forName("org.postgresql.Driver");
            connection= DriverManager.getConnection(url);
        } catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public int save(Student st){
        int res=0;
        String sql="insert into student values(?,?,?)";
        try{
            PreparedStatement pstm=connection.prepareStatement(sql);
            pstm.setInt(1,st.getId());
            pstm.setString(2,st.getName());
            pstm.setInt(3, st.getAge());
            res= pstm.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return res;
    }
    public int update(Student st) {
        int res = 0;
        String sql = "UPDATE student SET name = ?, age = ? WHERE id = ?";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setString(1, st.getName());
            pstm.setInt(2, st.getAge());
            pstm.setInt(3, st.getId());

            res = pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }
    public int delete(Student st){
        int res=0;
        String sql="delete from student where id=?";
        try (PreparedStatement pstm = connection.prepareStatement(sql)) {

            pstm.setInt(1, st.getId());

            res = pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }
    public Student fetchById(int id) {
        Student st = null;
        String sql = "SELECT * FROM student WHERE id = ?";

        try (PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();

            if (rs.next()) {
                st = new Student();
                st.setId(rs.getInt("id"));
                st.setName(rs.getString("name"));
                st.setAge(rs.getInt("age"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return st;
    }

    public List<Student> fetchAll() throws SQLException {
        List<Student>list=new ArrayList<Student>();
        String sql="select * from student";
       Statement stm= connection.createStatement();
       ResultSet resultSet=stm.executeQuery(sql);//It will result object for ResultSet
        while(resultSet.next()){
            list.add(new Student(resultSet.getInt(1),
                    resultSet.getString(2),
                    resultSet.getInt(3)));

            System.out.println( "Id: "+ resultSet.getInt(1));
            System.out.println("Name: "+ resultSet.getString(2));
            System.out.println("Age: "+ resultSet.getInt(3));
        }
    return list;
    }


    public boolean exitss() throws SQLException {
        boolean flag=false;
        connection.close();
        flag=true;
        return flag;
    }
}
