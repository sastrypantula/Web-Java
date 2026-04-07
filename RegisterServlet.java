import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/javalab","root","Sastry@2097");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(username, password) VALUES(?,?)");
            ps.setString(1, user);
            ps.setString(2, pass);

            int i = ps.executeUpdate();
            if(i > 0){
                out.println("<h2>Registration is successful</h2>");
            } else {
                out.println("<h2>Registration failed</h2>");
            }

            con.close();
        } catch(Exception e){
            e.printStackTrace(out); // shows exact error in browser
        }
    }
}