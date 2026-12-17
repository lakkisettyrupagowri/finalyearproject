<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>NPCR Report</title>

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

<button class="navbar-toggler"
type="button"
data-bs-toggle="collapse"
data-bs-target="#navbarNav">

<span class="navbar-toggler-icon">

</span>

</button>

<div class="collapse navbar-collapse"
id="navbarNav">

<ul class="navbar-nav ms-auto">

<li class="nav-item">

<a class="nav-link"
href="index">

<i class="fas fa-home"></i>

Home

</a>

</li>

<li class="nav-item">

<a class="nav-link"
href="analyst_dashboard">

<i class="fas fa-chart-line"></i>

Dashboard

</a>

</li>

<li class="nav-item dropdown">

<a class="nav-link dropdown-toggle"
href="#"
role="button"
data-bs-toggle="dropdown">

<i class="fas fa-file-alt"></i>

Reports

</a>

<ul class="dropdown-menu">

<li>

<a class="dropdown-item"
href="entropy_report">

Entropy Report

</a>

</li>

<li>

<a class="dropdown-item"
href="npcr_report">

NPCR Report

</a>

</li>

<li>

<a class="dropdown-item"
href="uaci_reports">

UACI Report

</a>

</li>

<li>

<a class="dropdown-item"
href="mse_reports">

MSE Report

</a>

</li>

<li>

<a class="dropdown-item"
href="psnr_report">

PSNR Report

</a>

</li>

<li>

<a class="dropdown-item"
href="correlation_report">

Correlation Report

</a>

</li>

<li>

<a class="dropdown-item"
href="execution_time_report">

Execution Time Report

</a>

</li>

</ul>

</li>

<li class="nav-item">

<a class="nav-link"
href="security_analyst">

<i class="fas fa-chart-bar"></i>

Charts

</a>

</li>

<li class="nav-item">

<a class="nav-link"
href="metrics_explanation">

<i class="fas fa-book"></i>

Metrics Guide

</a>

</li>

<li class="nav-item">

<a class="nav-link"
href="GenerateSecurityReportServlet">

<i class="fas fa-file-pdf"></i>

PDF Report

</a>

</li>

<li class="nav-item">

<a class="btn btn-danger ms-2"
href="analyst_login">

<i class="fas fa-sign-out-alt"></i>

Logout

</a>

</li>

</ul>

</div>

</div>

</nav>


<div class="container content">

<h2 class="page-title">

NPCR Analysis Report

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<tr>

<th>Image ID</th>

<th>NPCR (%)</th>

<th>Status</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(
"select image_id,npcr "
+
"from encryption_reports");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

double npcr =
rs.getDouble("npcr");

%>

<tr>

<td>
<%=rs.getInt("image_id")%>
</td>

<td>
<%=npcr%>
</td>

<td>

<%

if(npcr >= 99)
{
%>

<span class="badge bg-success">

Excellent

</span>

<%
}
else
{
%>

<span class="badge bg-danger">

Needs Improvement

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

</body>
</html>
