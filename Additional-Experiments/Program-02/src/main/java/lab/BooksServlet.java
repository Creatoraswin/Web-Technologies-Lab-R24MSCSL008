package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.sql.*;
@WebServlet("/books")
public class BooksServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = System.getenv("LAB_DB_URL"), user = System.getenv("LAB_DB_USER"), password = System.getenv("LAB_DB_PASSWORD");
        if (url == null || user == null || password == null) { response.sendError(500,"Configure database environment variables first"); return; }
        StringBuilder rows = new StringBuilder();
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement statement = connection.prepareStatement("SELECT id,title,price FROM books ORDER BY id"); ResultSet rs = statement.executeQuery()) {
            while (rs.next()) rows.append("<tr><td>").append(rs.getInt("id")).append("</td><td>").append(escape(rs.getString("title"))).append("</td><td>").append(rs.getBigDecimal("price")).append("</td></tr>");
        } catch (SQLException e) { getServletContext().log("Database query failed", e); response.sendError(500,"Database connection or query failed"); return; }
        LabPage.render(response, "Book catalog from MySQL", "<p>Records retrieved with JDBC and a prepared statement.</p><table><thead><tr><th>ID</th><th>Title</th><th>Price (INR)</th></tr></thead><tbody>" + rows + "</tbody></table><a class='action' href='books'>Reload records</a>");
    }
    private static String escape(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
