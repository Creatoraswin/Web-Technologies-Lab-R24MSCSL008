<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Armstrong number</title>

<link rel="stylesheet" href="lab.css">
</head>
<body>
<div class="lab-shell"><div class="lab-banner"><strong>WEB TECHNOLOGIES LAB</strong><span>Week 12 / Program 02</span></div><main class="lab-content"><h1>Armstrong number</h1><form method="get"><label>Number <input name="n" type="number" min="0" max="999999999" required></label><button>Check</button></form>
<% String raw = request.getParameter("n"); if (raw != null) {
try { int n = Integer.parseInt(raw); if (n < 0 || n > 999999999) throw new NumberFormatException(); String digits = Integer.toString(n); long sum = 0;
for (char digit : digits.toCharArray()) { long power = 1; for (int i=0;i<digits.length();i++) power *= digit-'0'; sum += power; }
%><p class="result"><%= n %> is <%= sum == n ? "an Armstrong number" : "not an Armstrong number" %>.</p><h2>Calculation</h2><p>Digit count: <%= digits.length() %>; sum of powered digits: <%= sum %>.</p>
<% } catch (NumberFormatException e) { %><p>Enter a nonnegative integer up to 999999999.</p><% } } %></main><footer class="lab-footer">R24MSCSL008 • Learn • Implement • Verify</footer></div>
</body>
</html>
