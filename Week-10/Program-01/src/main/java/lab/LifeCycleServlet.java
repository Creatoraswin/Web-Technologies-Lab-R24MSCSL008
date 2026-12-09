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
        response.setContentType("text/html;charset=UTF-8"); LabPage.render(response, "Servlet life cycle", "<p class='result'>Servlet service() called</p><h2>Life cycle stages</h2><ol><li>init() — called at deployment</li><li>service() — called for each request</li><li>destroy() — called at undeployment</li></ol><p>Inspect the Tomcat logs for the actual method calls.</p><a class='action' href='life'>Send another request</a>");
    }
    public String getServletInfo() { return "Life cycle demonstration"; }
    public void destroy() { config.getServletContext().log("destroy() called"); }
}
