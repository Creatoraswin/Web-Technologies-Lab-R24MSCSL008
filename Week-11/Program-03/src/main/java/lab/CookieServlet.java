package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
@WebServlet("/cookies")
public class CookieServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int count = 0;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) for (Cookie c : cookies) if ("labVisits".equals(c.getName())) {
            try { count = Math.max(0, Math.min(999999, Integer.parseInt(c.getValue()))); } catch (NumberFormatException ignored) { count = 0; }
        }
        Cookie cookie = new Cookie("labVisits", String.valueOf(count + 1)); cookie.setPath(request.getContextPath()); cookie.setHttpOnly(true); cookie.setSecure(request.isSecure()); cookie.setAttribute("SameSite", "Lax"); cookie.setMaxAge(600); response.addCookie(cookie);
        response.setContentType("text/html;charset=UTF-8"); response.setHeader("Cache-Control", "no-store"); LabPage.render(response, "Cookie visit tracker", "<p class='result'>Cookie visits: " + (count + 1) + "</p><p>Cookie name: labVisits • Max age: 600 seconds • HttpOnly</p><a class='action' href='cookies'>Refresh</a>");
    }
}
