<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>
Secure Image Encryption and Sharing System
</title>

<link href=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
}

body{
background:#f4f6f9;
font-family:'Segoe UI',sans-serif;
}

/* Navbar */

.navbar{
background:#0d1b2a !important;
box-shadow:0px 2px 10px rgba(0,0,0,0.2);
}

.navbar-brand{
font-size:24px;
font-weight:bold;
color:white !important;
}

.nav-link{
color:white !important;
font-weight:500;
margin-left:10px;
}

.nav-link:hover{
color:#0dcaf0 !important;
}

/* Hero Section */

.hero{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_bg.png");

background-size:cover;
background-position:center;
background-repeat:no-repeat;

height:500px;

display:flex;
flex-direction:column;
justify-content:center;
align-items:center;

text-align:center;
color:white;

}

.hero h1{
font-size:52px;
font-weight:bold;
margin-bottom:15px;
text-shadow:2px 2px 5px black;
}

.hero p{
font-size:22px;
margin-bottom:25px;
}

/* Section Title */

.section-title{
text-align:center;
font-weight:bold;
color:#0d1b2a;
margin-bottom:30px;
}

/* Cards */

.card{
border:none;
border-radius:15px;
transition:0.4s;
box-shadow:0px 4px 15px rgba(0,0,0,0.15);
overflow:hidden;
}

.card:hover{
transform:translateY(-8px);
}

.card-body{
padding:25px;
}

.card h4{
font-weight:bold;
color:#0d1b2a;
}

.card p{
color:#555;
}

/* Buttons */

.btn{
border-radius:30px;
font-weight:600;
}

/* Features */

.feature-card{
text-align:center;
padding:20px;
}

.feature-card i{
font-size:50px;
color:#0d6efd;
margin-bottom:15px;
}

.feature-card h5{
font-weight:bold;
}

/* Footer */

.footer{
background:#0d1b2a;
color:white;
padding:20px;
text-align:center;
margin-top:60px;
}

.footer p{
margin:0;
}

/* Responsive */

@media(max-width:768px){

.hero{
height:400px;
padding:20px;
}

.hero h1{
font-size:34px;
}

.hero p{
font-size:18px;
}

}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark sticky-top">

<div class="container">

<a class="navbar-brand" href="#">

<i class="fas fa-shield-alt"></i>
Secure Image System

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
<a class="nav-link" href="#">
Home
</a>
</li>

<li class="nav-item">
<a class="nav-link" href="#modules">
Modules
</a>
</li>

<li class="nav-item">
<a class="nav-link" href="#features">
Features
</a>
</li>

<li class="nav-item">
<a class="nav-link" href="#footer">
Contact
</a>
</li>

</ul>

</div>

</div>

</nav>

<!-- Hero Section -->

<div class="hero">

<h1>
Secure Image Encryption and Sharing System
</h1>

<p>
Using Hybrid Fibonacci – Tribonacci – SVD Algorithm
</p>

<a href="#modules"
class="btn btn-primary btn-lg">

Get Started

</a>

</div>

<!-- Login Modules -->

<div class="container mt-5"
id="modules">

<h2 class="section-title">
System Modules
</h2>

<div class="row g-4">

<!-- Owner -->

<div class="col-md-3">

<div class="card h-100">

<div class="card-body text-center">

<h4>Owner</h4>

<p>
Upload, Encrypt and Share Images
</p>

<a href="owner_register"
class="btn btn-primary w-100 mb-2">

Register

</a>

<a href="owner_login"
class="btn btn-success w-100">

Login

</a>

</div>

</div>

</div>

<!-- User -->

<div class="col-md-3">

<div class="card h-100">

<div class="card-body text-center">

<h4>Request User</h4>

<p>
Request and Download Images
</p>

<a href="request_user_register"
class="btn btn-primary w-100 mb-2">

Register

</a>

<a href="request_user_login"
class="btn btn-success w-100">

Login

</a>

</div>

</div>

</div>

<!-- Analyst -->

<div class="col-md-3">

<div class="card h-100">

<div class="card-body text-center">

<h4>Security Analyst</h4>

<p>
Analyze Encryption Security Metrics
</p>

<a href="analyst_login"
class="btn btn-dark w-100">

Login

</a>

</div>

</div>

</div>

<!-- Admin -->

<div class="col-md-3">

<div class="card h-100">

<div class="card-body text-center">

<h4>Admin</h4>

<p>
Manage Entire System
</p>

<a href="admin_login"
class="btn btn-danger w-100">

Login

</a>

</div>

</div>

</div>

</div>

</div>

<!-- Features -->

<div class="container mt-5"
id="features">

<h2 class="section-title">
System Features
</h2>

<div class="row g-4">

<div class="col-md-3">

<div class="card feature-card">

<i class="fas fa-lock"></i>

<h5>Image Encryption</h5>

<p>
Fibonacci + Tribonacci + SVD Encryption
</p>

</div>

</div>

<div class="col-md-3">

<div class="card feature-card">

<i class="fas fa-share-alt"></i>

<h5>Secure Sharing</h5>

<p>
Authorized Request Based Access
</p>

</div>

</div>

<div class="col-md-3">

<div class="card feature-card">

<i class="fas fa-key"></i>

<h5>Access Keys</h5>

<p>
Owner Controlled Image Downloads
</p>

</div>

</div>

<div class="col-md-3">

<div class="card feature-card">

<i class="fas fa-chart-line"></i>

<h5>Security Analytics</h5>

<p>
Entropy, NPCR, UACI and PSNR Analysis
</p>

</div>

</div>

</div>

</div>

<!-- Footer -->

<footer class="footer"
id="footer">

<p>

© 2026 Secure Image Encryption and Sharing System
<br>

Designed Using Hybrid Fibonacci-Tribonacci-SVD Encryption Technique

</p>

</footer>

<script src=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>