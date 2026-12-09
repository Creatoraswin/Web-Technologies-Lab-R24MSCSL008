<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login</title>

<link rel="stylesheet" href="lab.css">
</head>
<body>
<div class="lab-shell"><div class="lab-banner"><strong>WEB TECHNOLOGIES LAB</strong><span>Additional-Experiments / Program 03</span></div><main class="lab-content"><h1>Lab login</h1><% if (Boolean.TRUE.equals(request.getAttribute("failed"))) { %><p>Invalid credentials.</p><% } %><form method="post" action="auth"><input type="hidden" name="csrf" value="<%= session.getAttribute("csrf") %>"><p><label>Username <input name="username" required autocomplete="username"></label></p><p><label>Password <input name="password" type="password" required autocomplete="current-password"></label></p><button>Login</button></form></main><footer class="lab-footer">R24MSCSL008 • Learn • Implement • Verify</footer></div>
</body>
</html>
