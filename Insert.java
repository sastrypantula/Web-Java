import java.sql.*;

public class Insert {
    public static void main(String[] args) {

        try {
                  Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/javalab",
                "root",
                "Sastry@2097"
            );


            Statement st = con.createStatement();

            st.executeUpdate("INSERT INTO users VALUES('ram','111')");

            System.out.println("Inserted Successfully");

        } catch(Exception e){
            System.out.println(e);
        }
    }
}