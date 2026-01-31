import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String name = request.getParameter("username");

        // Create session and store user data
        HttpSession session = request.getSession();
        session.setAttribute("user", name);

        // Send user to the dashboard
        response.sendRedirect("dashboard");
    }
}