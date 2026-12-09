package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8"); response.setContentType("text/plain;charset=UTF-8");
        String name = request.getParameter("name"), role = request.getParameter("role"), roll = request.getParameter("roll"), dept = request.getParameter("department");
        boolean valid = name != null && name.trim().matches("[A-Za-z ]{3,60}") && !name.trim().isEmpty() &&
            (("student".equals(role) && roll != null && roll.matches("[A-Za-z0-9]{4,20}")) || ("faculty".equals(role) && dept != null && dept.trim().matches("[A-Za-z ]{2,50}")));
        if (!valid) { response.setStatus(400); response.getWriter().println("Invalid form data. Check name, role and required role-specific field."); return; }
        response.getWriter().println("Registration validated by server for role: " + role + " (demo only).");
    }
}
