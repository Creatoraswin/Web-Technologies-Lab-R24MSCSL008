package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
public class ParameterServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().println("Servlet init parameter: " + getServletConfig().getInitParameter("course"));
        response.getWriter().println("Context parameter: " + getServletContext().getInitParameter("college"));
    }
}
