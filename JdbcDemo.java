import java.sql.*;

public class JdbcDemo{
    public static void main(String[] args) throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","Ram","chari");
        System.out.println("connnected");
        Statement stmt=con.createStatement();//returnts statement object
        int h=stmt.executeUpdate("create table stu(sno number(3),name varchar(10),grade varchar(2));");
        System.out.println(h);
    }
}
