<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Multiplication table</title>

</head>
<body>
<h1>Multiplication table</h1><form method="get"><label>Number <input name="n" type="number" min="-1000000" max="1000000" step="1" required></label><button>Generate</button></form>
<% String raw = request.getParameter("n"); if (raw != null) {
try { int n = Integer.parseInt(raw); if (n < -1000000 || n > 1000000) throw new NumberFormatException(); %>
<table border="1"><caption>Table of <%= n %></caption><tr><th>Expression</th><th>Result</th></tr>
<% for (int i = 1; i <= 10; i++) { %><tr><td><%= n %> × <%= i %></td><td><%= n*i %></td></tr><% } %></table>
<% } catch (NumberFormatException e) { %><p>Enter an integer between -1000000 and 1000000.</p><% } } %>
</body>
</html>
