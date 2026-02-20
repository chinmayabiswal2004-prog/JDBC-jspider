package connectionPooling;
import java.sql.Connection;
import java.sql.Statement;

public class TestApp  {
    public static void main(String[] args) {
        try {
            Connection con = ConnectionPool.getConnection();

            Statement st = con.createStatement();
            st.executeUpdate("INSERT INTO student VALUES (2,'chinmaya',22)");

            System.out.println("Inserted Successfully");

            ConnectionPool.releaseConnection(con);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}