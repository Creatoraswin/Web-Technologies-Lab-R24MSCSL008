<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Armstrong number</title>

</head>
<body>
<h1>Armstrong number</h1><form method="get"><label>Number <input name="n" type="number" min="0" max="999999999" required></label><button>Check</button></form>
<% String raw = request.getParameter("n"); if (raw != null) {
try { int n = Integer.parseInt(raw); if (n < 0 || n > 999999999) throw new NumberFormatException(); String digits = Integer.toString(n); long sum = 0;
for (char digit : digits.toCharArray()) { long power = 1; for (int i=0;i<digits.length();i++) power *= digit-'0'; sum += power; }
%><p><%= n %> is <%= sum == n ? "an Armstrong number" : "not an Armstrong number" %>.</p>
<% } catch (NumberFormatException e) { %><p>Enter a nonnegative integer up to 999999999.</p><% } } %>
</body>
</html>
