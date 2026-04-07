import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalab","root","Sastry@2097");

           PreparedStatement ps = con.prepareStatement( "SELECT username FROM users WHERE username=? AND password=?");
ps.setString(1, user);
ps.setString(2, pass);
ResultSet rs = ps.executeQuery();

if(rs.next()){
    out.println("<h2>Login Success</h2>");
    // or res.sendRedirect("welcome.html") if welcome.html exists
} else {
    out.println("<h2>Invalid Username or Password</h2>");
}
            con.close();
        } catch(Exception e){
            e.printStackTrace(out);
        }
    }
}