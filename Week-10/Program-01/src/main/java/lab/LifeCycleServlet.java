package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet(value="/life", loadOnStartup=1)
public class LifeCycleServlet implements Servlet {
    private ServletConfig config;
    public void init(ServletConfig config) { this.config = config; config.getServletContext().log("init() called"); }
    public ServletConfig getServletConfig() { return config; }
    public void service(ServletRequest request, ServletResponse response) throws IOException {
        config.getServletContext().log("service() called");
        response.setContentType("text/plain;charset=UTF-8"); response.getWriter().println("Servlet service() called");
    }
    public String getServletInfo() { return "Life cycle demonstration"; }
    public void destroy() { config.getServletContext().log("destroy() called"); }
}
