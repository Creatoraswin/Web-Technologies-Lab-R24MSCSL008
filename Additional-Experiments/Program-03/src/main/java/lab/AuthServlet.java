package lab;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.security.*;
import java.util.Base64;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

@WebServlet(value="/auth", loadOnStartup=1)
public class AuthServlet extends HttpServlet {
    private final SecureRandom random = new SecureRandom();
    private String configuredUser;
    private byte[] salt, storedHash;
    private byte[] hash(char[] password, byte[] salt) throws GeneralSecurityException {
        PBEKeySpec spec = new PBEKeySpec(password, salt, 600000, 256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        finally { spec.clearPassword(); Arrays.fill(password, '\0'); }
    }
    @Override public void init() throws ServletException {
        configuredUser = System.getenv("LAB_AUTH_USER"); String secret = System.getenv("LAB_AUTH_PASSWORD");
        if (configuredUser == null || !configuredUser.matches("[A-Za-z0-9_]{3,40}") || secret == null || secret.length() < 12 || secret.length() > 128) throw new ServletException("Set LAB_AUTH_USER and LAB_AUTH_PASSWORD (12–128 characters)");
        salt = new byte[16]; random.nextBytes(salt);
        try { storedHash = hash(secret.toCharArray(), salt); } catch (GeneralSecurityException e) { throw new ServletException(e); }
    }
    private String token() { byte[] b = new byte[32]; random.nextBytes(b); return Base64.getUrlEncoder().withoutPadding().encodeToString(b); }
    private void view(HttpServletRequest req, HttpServletResponse res, String page) throws ServletException, IOException { req.getRequestDispatcher("/WEB-INF/" + page + ".jsp").forward(req,res); }
    private void headers(HttpServletResponse res) { res.setHeader("Cache-Control","no-store"); res.setHeader("X-Content-Type-Options","nosniff"); res.setHeader("Content-Security-Policy","default-src 'none'; style-src 'self'; form-action 'self'; frame-ancestors 'none'; base-uri 'none'"); }
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        headers(res); if (!req.isSecure()) { res.sendError(403,"HTTPS required"); return; }
        HttpSession s = req.getSession(); s.setMaxInactiveInterval(600);
        if (s.getAttribute("csrf") == null) s.setAttribute("csrf",token());
        view(req,res,s.getAttribute("user") == null ? "login" : "home");
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        headers(res); if (!req.isSecure()) { res.sendError(403,"HTTPS required"); return; }
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("csrf") == null || !s.getAttribute("csrf").equals(req.getParameter("csrf"))) { res.sendError(403,"Invalid form token"); return; }
        if ("logout".equals(req.getParameter("action"))) { s.invalidate(); res.sendRedirect("auth"); return; }
        if (s.getAttribute("user") != null) { res.sendRedirect("auth"); return; }
        String user = req.getParameter("username"), pass = req.getParameter("password");
        if (pass == null || pass.length() > 128) { res.sendError(400,"Invalid input"); return; }
        // A small per-session attempt limit for a local lab; production needs shared account/IP throttling.
        synchronized (s) {
            Integer attempts = (Integer)s.getAttribute("attempts"); int count = attempts == null ? 0 : attempts;
            if (count >= 5) { res.sendError(429,"Too many attempts in this session"); return; }
            s.setAttribute("attempts",count+1);
            try {
                boolean match = MessageDigest.isEqual(storedHash,hash(pass.toCharArray(),salt));
                if (!match || !configuredUser.equals(user)) { req.setAttribute("failed",Boolean.TRUE); view(req,res,"login"); return; }
            } catch (GeneralSecurityException e) { throw new ServletException(e); }
            req.changeSessionId(); s.setAttribute("user",configuredUser); s.setAttribute("csrf",token()); s.removeAttribute("attempts");
        }
        res.sendRedirect("auth");
    }
}
