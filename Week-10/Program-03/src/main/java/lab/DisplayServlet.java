package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet("/display")
public class DisplayServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8"); response.setContentType("text/html;charset=UTF-8"); response.setHeader("Cache-Control", "no-store");
        String username = request.getParameter("username"); String password = request.getParameter("password");
        if (username == null || password == null) { response.sendError(400,"Missing fields"); return; }
        response.getWriter().println("<h1>Submitted demo data</h1><p>Username: " + escape(username) + "</p><p>Demo password: " + escape(password) + "</p>");
    }
    private static String escape(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
