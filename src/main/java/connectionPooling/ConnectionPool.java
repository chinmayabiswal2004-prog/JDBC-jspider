package connectionPooling;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class ConnectionPool {

    private static final String URL = "jdbc:postgresql://localhost:5432/school";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123";

    private static final int INITIAL_POOL_SIZE = 5;

    private static ArrayList<Connection> pool = new ArrayList<>();

    static {
        try {
            Class.forName("org.postgresql.Driver");

            for (int i = 0; i < INITIAL_POOL_SIZE; i++) {
                Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
                pool.add(con);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        if (pool.size() > 0) {
            return pool.remove(0);
        } else {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    public static void releaseConnection(Connection con) {
        if (con != null) {
            pool.add(con);
        }
    }
}