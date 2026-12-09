package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
public class ParameterServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        LabPage.render(response, "Configuration parameters", "<table><tr><th>Scope</th><th>Parameter</th><th>Value</th></tr><tr><td>Servlet</td><td>course</td><td>" + getServletConfig().getInitParameter("course") + "</td></tr><tr><td>Application</td><td>college</td><td>" + getServletContext().getInitParameter("college") + "</td></tr></table>");
    }
}
