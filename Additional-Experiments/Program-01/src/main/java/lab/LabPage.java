package lab;

import jakarta.servlet.ServletResponse;
import java.io.IOException;

/** Shared presentation helper; business logic remains in the servlet. */
public final class LabPage {
    private LabPage() { }
    public static void render(ServletResponse response, String title, String content) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().print("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>"
            + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
            + "<title>" + title + "</title><link rel='stylesheet' href='lab.css'></head><body>"
            + "<div class='lab-shell'><div class='lab-banner'><strong>WEB TECHNOLOGIES LAB</strong>"
            + "<span>Additional-Experiments / Program 01</span></div><main class='lab-content'><h1>" + title + "</h1>"
            + content + "</main><footer class='lab-footer'>R24MSCSL008 • Learn • Implement • Verify</footer></div></body></html>");
    }
}
