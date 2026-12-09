package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.math.BigDecimal;
@WebServlet("/add")
public class AddServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        try {
            String a = request.getParameter("a"), b = request.getParameter("b");
            if (a == null || b == null || !a.matches("-?\\d{1,12}(\\.\\d{1,6})?") || !b.matches("-?\\d{1,12}(\\.\\d{1,6})?")) throw new NumberFormatException();
            BigDecimal first = new BigDecimal(a);
            BigDecimal second = new BigDecimal(b);
            BigDecimal sum = first.add(second);
            LabPage.render(response, "Addition result", "<table><tr><th>First number</th><td>" + first + "</td></tr><tr><th>Second number</th><td>" + second + "</td></tr></table><p class='result'>Sum = " + sum.stripTrailingZeros().toPlainString() + "</p><a class='action' href='index.html'>Calculate again</a>");
        } catch (NumberFormatException e) { response.setStatus(400); LabPage.render(response, "Invalid input", "<p>Enter two valid decimal numbers (up to 12 integer and 6 fractional digits).</p><a href='index.html'>Try again</a>"); }
    }
}
