import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get session without creating a new one
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            String name = (String) session.getAttribute("user");
            out.print("<h1>Dashboard</h1>");
            out.print("<p>Welcome back, <b>" + name + "</b>!</p>");
            out.print("<a href='logout'>Logout</a>");
        } else {
            out.print("<p style='color:red;'>Session expired or not found. Please login.</p>");
            out.print("<a href='index.html'>Back to Login</a>");
        }
    }
}