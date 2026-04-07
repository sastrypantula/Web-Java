import java.sql.*;

public class Update {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/javalab",
                "root",
                "Sastry@2097"
            );

            Statement st = con.createStatement();
            st.executeUpdate("UPDATE users SET password='999' WHERE username='ram'");

            System.out.println("Updated Successfully");

            con.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}