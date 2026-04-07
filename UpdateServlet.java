import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class UpdateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String user = req.getParameter("username");
        String newpass = req.getParameter("newpass");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalab","root","Sastry@2097");

            PreparedStatement ps = con.prepareStatement("UPDATE users SET password=? WHERE username=?");
            ps.setString(1, newpass);
            ps.setString(2, user);
            int i = ps.executeUpdate();

            if(i > 0){
                out.println("<h2>Password updated successfully</h2>");
            } else {
                out.println("<h2>User not found</h2>");
            }
            con.close();
        } catch(Exception e){
            e.printStackTrace(out);
        }
    }
}