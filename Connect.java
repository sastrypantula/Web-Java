import java.sql.*;

public class Connect {
    public static void main(String[] args) {
        try {
            // 1. Load the driver explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/javalab",
                "root",
                "Sastry@2097"
            );

            System.out.println("Connected Successfully");

            con.close();

        } catch(Exception e){
            e.printStackTrace(); // shows full error if something fails
        }
    }
}