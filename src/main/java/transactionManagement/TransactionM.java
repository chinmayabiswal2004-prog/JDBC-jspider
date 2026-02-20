package transactionManagement;
//By default, the setAutoCommit(true) method is true that is the reason whenever we call execute method or executeUpdate method data will be saved in database table.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
public class TransactionM {
 private static String url="jdbc:postgresql://localhost:5432/school";
 private static String username="postgres";
 private static String pass="123";

 public static void main(String[] args) throws ClassNotFoundException, SQLException {
     //1st
     Class.forName("org.postgresql.Driver");
     System.out.println("Driver loaded");

     //2nd
     Connection con = DriverManager.getConnection(url,username,pass);
     System.out.println("Connection established");

     Statement statement=con.createStatement();
     con.setAutoCommit(false);
     String sql1="insert into flight values(7342,'AIR-ASIA','BLR','BBSR')";

      statement.execute(sql1);

     String sql3="insert into passenger values(47,'rocky',21,5200)";
     statement.execute(sql3);

     Savepoint savepoint= con.setSavepoint();

     String sql2="insert into payment values(103,'chinmaya','success')";
     statement.execute(sql2);



     if(IsTrue.isTrue()){
         System.out.println("Payment is done");
         con.commit();
     }else{
         System.out.println("payment is not done");
         con.rollback(savepoint);
         con.commit();
     }
     System.out.println("done");
     statement.close();
     con.close();
 }
}