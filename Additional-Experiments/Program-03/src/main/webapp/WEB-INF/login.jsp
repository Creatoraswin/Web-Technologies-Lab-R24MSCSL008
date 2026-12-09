<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login</title>

</head>
<body>
<h1>Lab login</h1><% if (Boolean.TRUE.equals(request.getAttribute("failed"))) { %><p>Invalid credentials.</p><% } %><form method="post" action="auth"><input type="hidden" name="csrf" value="<%= session.getAttribute("csrf") %>"><p><label>Username <input name="username" required autocomplete="username"></label></p><p><label>Password <input name="password" type="password" required autocomplete="current-password"></label></p><button>Login</button></form>
</body>
</html>
