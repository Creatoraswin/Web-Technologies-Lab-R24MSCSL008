<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Authenticated home</title>

<link rel="stylesheet" href="lab.css">
</head>
<body>
<div class="lab-shell"><div class="lab-banner"><strong>WEB TECHNOLOGIES LAB</strong><span>Additional-Experiments / Program 03</span></div><main class="lab-content"><h1>Welcome, <%= session.getAttribute("user") %></h1><p>You have an authenticated server session.</p><form method="post" action="auth"><input type="hidden" name="csrf" value="<%= session.getAttribute("csrf") %>"><input type="hidden" name="action" value="logout"><button>Logout</button></form></main><footer class="lab-footer">R24MSCSL008 • Learn • Implement • Verify</footer></div>
</body>
</html>
