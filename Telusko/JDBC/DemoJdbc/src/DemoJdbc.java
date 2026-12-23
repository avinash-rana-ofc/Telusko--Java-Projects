import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DemoJdbc {
    public static void main(String[] args) throws Exception {
        /*
        * import package
        * load and register
        * create connection
        * create statement
        * execute statement
        * process the results
        * close
        * */

        String url = "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "root";
        //String sql = "SELECT * FROM student WHERE sid = 2";
        //String sql = "SELECT sname FROM student WHERE sid = 1";
        String sql = "SELECT * FROM student";

        Class.forName("org.postgresql.Driver");
        Connection conn = DriverManager.getConnection(url, uname, pass);

        System.out.println("Connection Established");

        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        //System.out.println(rs.next()); //gives boolean value is next row exist

        while(rs.next()){
            System.out.print(rs.getInt(1) + " - ");
            System.out.print(rs.getString(2) + " - ");
            System.out.println(rs.getInt(3));
        }

//        String name = rs.getString("sname");
//        System.out.println("The student name is "+ name);

        conn.close();
        System.out.println("Connection closed");
    }
}
