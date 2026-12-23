import java.sql.*;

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
        //String sql = "SELECT * FROM student";
        String sql = "INSERT INTO student VALUES (?, ?, ?)";
        int sid = 101;
        String sname = "Ravi";
        int marks = 72;

        Class.forName("org.postgresql.Driver");
        Connection conn = DriverManager.getConnection(url, uname, pass);

        System.out.println("Connection Established");

        //Statement st = conn.createStatement();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, sid);
        ps.setString(2, sname);
        ps.setInt(3, marks);

        ps.execute();
        //System.out.println(rs.next()); //gives boolean value is next row exist



//        String name = rs.getString("sname");
//        System.out.println("The student name is "+ name);

        conn.close();
        System.out.println("Connection closed");
    }
}
