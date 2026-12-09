<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Authenticated home</title>

</head>
<body>
<h1>Welcome, <%= session.getAttribute("user") %></h1><p>You have an authenticated server session.</p><form method="post" action="auth"><input type="hidden" name="csrf" value="<%= session.getAttribute("csrf") %>"><input type="hidden" name="action" value="logout"><button>Logout</button></form>
</body>
</html>
