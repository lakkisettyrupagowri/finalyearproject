<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Execution Time Report</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<link rel="stylesheet"
href="css/style.css">

<style>

body{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_analyst_bg.png");

}

</style>

</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="#">

<i class="fas fa-user-secret"></i>

Security Analyst

</a>

<div class="collapse navbar-collapse">

<ul class="navbar-nav ms-auto">

<li class="nav-item">
<a class="nav-link" href="index">
Home
</a>
</li>

<li class="nav-item">
<a class="nav-link"
href="analyst_dashboard">
Dashboard
</a>
</li>

<li class="nav-item dropdown">

<a class="nav-link dropdown-toggle"
href="#"
role="button"
data-bs-toggle="dropdown">

Reports

</a>

<ul class="dropdown-menu">

<li><a class="dropdown-item" href="entropy_report">Entropy</a></li>

<li><a class="dropdown-item" href="npcr_report">NPCR</a></li>

<li><a class="dropdown-item" href="uaci_reports">UACI</a></li>

<li><a class="dropdown-item" href="mse_reports">MSE</a></li>

<li><a class="dropdown-item" href="psnr_report">PSNR</a></li>

<li><a class="dropdown-item" href="correlation_report">Correlation</a></li>

<li><a class="dropdown-item" href="execution_time_report">Execution Time</a></li>

</ul>

</li>

<li class="nav-item">
<a class="nav-link"
href="security_analyst">
Charts
</a>
</li>

<li class="nav-item">
<a class="nav-link"
href="metrics_explanation">
Metrics Guide
</a>
</li>

<li class="nav-item">
<a class="nav-link"
href="GenerateSecurityReportServlet">
PDF Report
</a>
</li>

<li class="nav-item">
<a class="btn btn-danger ms-2"
href="analyst_login">
Logout
</a>
</li>

</ul>

</div>

</div>

</nav>

<div class="container content">

<h2 class="page-title">

Execution Time Analysis Report

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<tr>

<th>Image ID</th>

<th>Encryption Time (ms)</th>

<th>Decryption Time (ms)</th>

<th>Status</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select image_id,"
+
"encryption_time,"
+
"decryption_time "
+
"from encryption_reports");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

double encTime =
rs.getDouble(
"encryption_time");

double decTime =
rs.getDouble(
"decryption_time");

double totalTime =
encTime + decTime;

%>

<tr>

<td>
<%=rs.getInt("image_id")%>
</td>

<td>
<%=encTime%>
</td>

<td>
<%=decTime%>
</td>

<td>

<%

if(totalTime < 500)
{
%>

<span class="badge bg-success">

Fast

</span>

<%
}
else if(totalTime < 2000)
{
%>

<span class="badge bg-warning">

Moderate

</span>

<%
}
else
{
%>

<span class="badge bg-danger">

Slow

</span>

<%
}
%>

</td>

</tr>

<%
}
%>

</table>

</div>

</div>

<div class="footer">

© 2026 Secure Image Encryption and Sharing System

<br>

Hybrid Fibonacci - Tribonacci - SVD Encryption Technique

</div>

<script src=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
