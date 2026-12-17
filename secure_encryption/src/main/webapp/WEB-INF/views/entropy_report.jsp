<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Entropy Report</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

body{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_analyst_bg.png");

background-size:cover;
background-position:center;
background-repeat:no-repeat;
background-attachment:fixed;

font-family:'Segoe UI',sans-serif;

min-height:100vh;
}

/* Navbar */

.navbar{

background:
rgba(0,0,0,0.85);

backdrop-filter:blur(10px);

box-shadow:0px 2px 10px rgba(0,0,0,0.5);
}

.navbar-brand{

font-size:24px;
font-weight:bold;
color:#00e5ff !important;
}

/* Content */

.content{

padding-top:100px;
padding-bottom:40px;
}

.page-title{

text-align:center;

color:white;

font-size:38px;

font-weight:bold;

margin-bottom:30px;

text-shadow:2px 2px 10px #000;
}

/* Report Card */

.report-card{

background:
rgba(255,255,255,0.12);

backdrop-filter:blur(15px);

border-radius:15px;

padding:25px;

box-shadow:
0px 5px 20px rgba(0,0,0,0.4);
}

.table{

background:white;
}

.table th{

background:#0d6efd;
color:white;
text-align:center;
}

.table td{

text-align:center;
vertical-align:middle;
}

/* Footer */

.footer{

background:
rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:15px;

margin-top:30px;
}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="#">

<i class="fas fa-user-secret"></i>

Security Analyst

</a>

<button class="navbar-toggler"
type="button"
data-bs-toggle="collapse"
data-bs-target="#menu">

<span class="navbar-toggler-icon"></span>

</button>

<div class="collapse navbar-collapse"
id="menu">

<ul class="navbar-nav ms-auto">

<li class="nav-item">

<a class="nav-link"
href="index">

<i class="fas fa-home"></i>

Home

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

<li>
<a class="dropdown-item"
href="entropy_report">
Entropy
</a>
</li>

<li>
<a class="dropdown-item"
href="npcr_report">
NPCR
</a>
</li>

<li>
<a class="dropdown-item"
href="uaci_reports">
UACI
</a>
</li>

<li>
<a class="dropdown-item"
href="mse_reports">
MSE
</a>
</li>

<li>
<a class="dropdown-item"
href="psnr_report">
PSNR
</a>
</li>

<li>
<a class="dropdown-item"
href="correlation_report">
Correlation
</a>
</li>

<li>
<a class="dropdown-item"
href="execution_time_report">
Execution Time
</a>
</li>

</ul>

</li>

<li class="nav-item">

<a class="nav-link"
href="analyst_dashboard">

Dashboard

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

<!-- Content -->

<div class="container content">

<h2 class="page-title">

Entropy Security Analysis

</h2>

<div class="report-card">

<table class="table table-bordered table-hover">

<tr>

<th>Image ID</th>

<th>Entropy Value</th>

<th>Security Status</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(
"select image_id,entropy "
+
"from encryption_reports");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

double entropy =
rs.getDouble("entropy");

%>

<tr>

<td>
<%=rs.getInt("image_id")%>
</td>

<td>
<%=entropy%>
</td>

<td>

<%

if(entropy > 7.5)
{
%>

<span class="badge bg-success">

Highly Secure

</span>

<%
}
else
{
%>

<span class="badge bg-danger">

Low Security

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

<!-- Footer -->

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
