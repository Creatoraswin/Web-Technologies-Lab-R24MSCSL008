package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet("/message")
public class MessageServlet extends GenericServlet {
    @Override public void service(ServletRequest request, ServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8"); response.getWriter().println("<!DOCTYPE html><html><body><h1>MVGR AUTONOMOUS</h1></body></html>");
    }
}
