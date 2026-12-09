<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="java.math.BigDecimal,java.math.RoundingMode" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Employee gross salary</title>

<link rel="stylesheet" href="lab.css">
</head>
<body>
<div class="lab-shell"><div class="lab-banner"><strong>WEB TECHNOLOGIES LAB</strong><span>Week 12 / Program 03</span></div><main class="lab-content"><h1>Gross salary calculator</h1><form method="post"><label>Basic salary (INR) <input name="basic" type="number" min="0" step="0.01" required></label><button>Calculate</button></form>
<% String raw = request.getParameter("basic"); if (raw != null) {
try { if (!raw.matches("\\d{1,12}(\\.\\d{1,2})?")) throw new NumberFormatException();
BigDecimal basic = new BigDecimal(raw).setScale(2); BigDecimal da = basic.multiply(new BigDecimal("0.90")).setScale(2,RoundingMode.HALF_UP); BigDecimal hra = basic.multiply(new BigDecimal("0.10")).setScale(2,RoundingMode.HALF_UP); BigDecimal gross = basic.add(da).add(hra);
%><table border="1"><tr><th>Basic</th><td><%= basic %></td></tr><tr><th>DA (90%)</th><td><%= da %></td></tr><tr><th>HRA (10%)</th><td><%= hra %></td></tr><tr><th>Gross salary</th><td><%= gross %></td></tr></table>
<% } catch (NumberFormatException e) { %><p>Enter a nonnegative salary with at most two decimal places.</p><% } } %></main><footer class="lab-footer">R24MSCSL008 • Learn • Implement • Verify</footer></div>
</body>
</html>
