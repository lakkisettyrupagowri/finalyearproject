<%@ page session="true" %>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Security Analyst Dashboard</title>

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

/* Dashboard */

.dashboard{

padding-top:100px;
padding-bottom:50px;
}

.dashboard-title{

color:white;

font-size:38px;

font-weight:bold;

text-align:center;

margin-bottom:40px;

text-shadow:2px 2px 10px #000;
}

/* Cards */

.metric-card{

background:
rgba(255,255,255,0.12);

backdrop-filter:blur(15px);

border:none;

border-radius:15px;

padding:20px;

box-shadow:
0px 5px 20px rgba(0,0,0,0.4);

transition:0.3s;
}

.metric-card:hover{

transform:translateY(-8px);

box-shadow:
0px 0px 25px rgba(0,229,255,0.6);
}

.metric-card a{

font-weight:bold;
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

<div class="ms-auto">

<a href="index"
class="btn btn-outline-light me-2">

<i class="fas fa-home"></i>

Home

</a>

<a href="analyst_login"
class="btn btn-danger">

<i class="fas fa-sign-out-alt"></i>

Logout

</a>

</div>

</div>

</nav>

<!-- Dashboard -->

<div class="container dashboard">

<h2 class="dashboard-title">

Security Analyst Dashboard

</h2>

<div class="row g-4">

<div class="col-md-4">
<div class="metric-card">
<a href="entropy_report"
class="btn btn-primary w-100">
Entropy Report
</a>
</div>
</div>

<div class="col-md-4">
<div class="metric-card">
<a href="npcr_report"
class="btn btn-success w-100">
NPCR Report
</a>
</div>
</div>

<div class="col-md-4">
<div class="metric-card">
<a href="uaci_reports"
class="btn btn-warning w-100">
UACI Report
</a>
</div>
</div>

<div class="col-md-4">
<div class="metric-card">
<a href="mse_reports"
class="btn btn-danger w-100">
MSE Report
</a>
</div>
</div>

<div class="col-md-4">
<div class="metric-card">
<a href="psnr_report"
class="btn btn-info w-100">
PSNR Report
</a>
</div>
</div>

<div class="col-md-4">
<div class="metric-card">
<a href="correlation_report"
class="btn btn-dark w-100">
Correlation Report
</a>
</div>
</div>

<div class="col-md-6">
<div class="metric-card">
<a href="execution_time_report"
class="btn btn-primary w-100">
Execution Time Report
</a>
</div>
</div>

<div class="col-md-6">
<div class="metric-card">
<a href="security_analyst"
class="btn btn-success w-100">
Security Charts
</a>
</div>
</div>

<div class="col-md-6">
<div class="metric-card">
<a href="GenerateSecurityReportServlet"
class="btn btn-danger w-100">
Download PDF Report
</a>
</div>
</div>

<div class="col-md-6">
<div class="metric-card">
<a href="metrics_explanation"
class="btn btn-secondary w-100">
Metrics Explanation
</a>
</div>
</div>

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
