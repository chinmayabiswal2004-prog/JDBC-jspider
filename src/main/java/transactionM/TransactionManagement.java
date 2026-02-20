package transactionM;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
public class TransactionManagement {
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
     String sql1="insert into flight values(7416,'AIR-ASIA','BLR','BBSR')";

      statement.execute(sql1);

     String sql3="insert into passenger values(7,'chinmaya',21,52000)";
     statement.execute(sql3);

  

     String sql2="insert into payment values(14,'rashid','success')";
     statement.execute(sql2);



     if(IsTrue.isTrue()){
         System.out.println("Payment is done");
         con.commit();
     }else{
         System.out.println("payment is not done");
         con.rollback();
         con.commit();
     }
     System.out.println("done");
     statement.close();
     con.close();
 }
}