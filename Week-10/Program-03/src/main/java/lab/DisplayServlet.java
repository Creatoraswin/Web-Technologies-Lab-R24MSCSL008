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
        LabPage.render(response, "Submitted demo data", "<table><tr><th>Field</th><th>Value</th></tr><tr><td>Username</td><td>" + escape(username) + "</td></tr><tr><td>Demo password</td><td>" + escape(password) + "</td></tr></table><p class='hint'>Never echo real passwords in a production application.</p><a class='action' href='index.html'>Try again</a>");
    }
    private static String escape(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
