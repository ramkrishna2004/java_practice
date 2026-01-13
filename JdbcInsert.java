import java.sql.*;
public class JdbcInsert {
    public static void main(String[] args) throws Exception{
        Class.forName("oracle.jdbc.driver.OracleDriver");
        System.out.println("Loaded");
        Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "Carpenter", "chari");
        Statement stmt=con.createStatement();
        //int r=stmt.executeUpdate("insert into emp values(4,'leela')");
        int r=stmt.executeUpdate("update emp set name='gowtham' where sno=4");
        System.out.println(r);
        ResultSet res=stmt.executeQuery("select * from emp");
        while (res.next()) {
            System.out.println(res.getInt("sno") + "    " + res.getString("name")); // Assuming sno is in column 1 and name is in column 2
        }
        con.close();
    }
}
