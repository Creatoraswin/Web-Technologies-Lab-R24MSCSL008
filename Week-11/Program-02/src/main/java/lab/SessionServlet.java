package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(); session.setMaxInactiveInterval(300);
        int count; synchronized(session) { Integer old = (Integer) session.getAttribute("count"); count = old == null ? 1 : old + 1; session.setAttribute("count", count); }
        response.setContentType("text/html;charset=UTF-8"); response.setHeader("Cache-Control", "no-store");
        response.getWriter().println("<h1>Session visits: " + count + "</h1><a href='session'>Refresh</a><form method='post' action='session'><button>End session</button></form>");
    }
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false); if (session != null) session.invalidate(); response.sendRedirect("session");
    }
}
