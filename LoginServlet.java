import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieving user input
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // Hardcoded login validation
        if(user.equals("admin") && pass.equals("12345")) {
            out.println("<h2>Welcome, " + user + "!</h2>");
            out.println("<p>Login Successful.</p>");
        } else {
            out.println("<h2>Invalid Login!</h2>");
            out.println("<p>Username or Password incorrect.</p>");
            out.println("<a href='login.html'>Try Again</a>");
        }
        
        out.close();
    }
}
