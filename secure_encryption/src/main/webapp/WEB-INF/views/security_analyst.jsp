<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<%

double entropy=0;
double npcr=0;
double uaci=0;
double mse=0;
double psnr=0;

double hcorr=0;
double vcorr=0;
double dcorr=0;

double encTime=0;
double decTime=0;

Connection con=
DBConnection.getConnection();

PreparedStatement ps=
con.prepareStatement(

"select * "
+
"from encryption_reports "
+
"order by report_id desc "
+
"limit 1");

ResultSet rs=
ps.executeQuery();

if(rs.next())
{

entropy=
rs.getDouble("entropy");

npcr=
rs.getDouble("npcr");

uaci=
rs.getDouble("uaci");

mse=
rs.getDouble("mse");

psnr=
rs.getDouble("psnr");

hcorr=
rs.getDouble(
"correlation_horizontal");

vcorr=
rs.getDouble(
"correlation_vertical");

dcorr=
rs.getDouble(
"correlation_diagonal");

encTime=
rs.getDouble(
"encryption_time");

decTime=
rs.getDouble(
"decryption_time");

}

%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>
Security Metrics Dashboard
</title>

<link rel="stylesheet"
href="css/style.css">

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

.content{

padding-top:100px;
padding-bottom:40px;
}

.page-title{

text-align:center;

color:white;

font-size:40px;

font-weight:bold;

margin-bottom:40px;

text-shadow:2px 2px 10px #000;
}

.card-glass{

background:
rgba(255,255,255,0.15);

backdrop-filter:blur(10px);

border-radius:20px;

padding:20px;

box-shadow:
0 8px 32px rgba(0,0,0,0.3);

margin-bottom:25px;

transition:0.3s;

border:
1px solid rgba(255,255,255,0.2);
}

.card-glass:hover{

transform:translateY(-5px);
}

.card-glass h5{

color:white;

font-weight:bold;
}

.metric{

font-size:28px;

font-weight:bold;

color:#0d6efd;
}

.navbar{

background:
rgba(0,0,0,0.85) !important;
}

.navbar-brand{

font-weight:bold;

font-size:24px;
}

.footer{

background:
rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:20px;

margin-top:30px;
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

<span class="navbar-toggler-icon"></span>

</button>

<div class="collapse navbar-collapse"
id="navbarNav">

<ul class="navbar-nav ms-auto">

<li class="nav-item">

<a class="nav-link"
href="index">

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

Security Metrics Dashboard

</h2>

<div class="row">

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Entropy</h5>

<div class="metric">
<%=entropy%>
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>NPCR</h5>

<div class="metric">
<%=npcr%>%
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>UACI</h5>

<div class="metric">
<%=uaci%>%
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>PSNR</h5>

<div class="metric">
<%=psnr%>
</div>

</div>

</div>

</div>

<div class="row">

<div class="col-md-3">

<div class="card-glass text-center">

<h5>MSE</h5>

<div class="metric">
<%=mse%>
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Horizontal Corr</h5>

<div class="metric">
<%=hcorr%>
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Vertical Corr</h5>

<div class="metric">
<%=vcorr%>
</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Diagonal Corr</h5>

<div class="metric">
<%=dcorr%>
</div>

</div>

</div>

</div>

<div class="row">

<div class="col-md-6">

<div class="card-glass text-center">

<h5>Encryption Time</h5>

<div class="metric">
<%=encTime%> ms
</div>

</div>

</div>

<div class="col-md-6">

<div class="card-glass text-center">

<h5>Decryption Time</h5>

<div class="metric">
<%=decTime%> ms
</div>

</div>

</div>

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