import java.sql.*;

public class Select {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/javalab",
                "root",
                "Sastry@2097"
            );

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM users");

            while(rs.next()){
                System.out.println(rs.getString("username") + " " + rs.getString("password"));
            }

            con.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}