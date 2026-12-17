<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Request User Login</title>

<link href=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

body{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_user.png");

background-size:cover;
background-position:center;
background-repeat:no-repeat;
background-attachment:fixed;

min-height:100vh;

font-family:'Segoe UI',sans-serif;
}

/* Navbar */

.navbar{
background:#0d1b2a !important;
}

.navbar-brand{
font-weight:bold;
font-size:24px;
}

.nav-link{
color:white !important;
margin-left:10px;
}

.nav-link:hover{
color:#0dcaf0 !important;
}


/* Login Section */

.login-container{
padding-top:120px;
padding-bottom:80px;
}

.page-title{
text-align:center;
color:white;
margin-bottom:30px;
}

.page-title h1{
font-weight:bold;
}

/* Card */

.card{
background:rgba(255,255,255,0.95);
border:none;
border-radius:15px;
box-shadow:0px 8px 30px rgba(0,0,0,0.4);
overflow:hidden;
}

.card-header{
background:#198754;
color:white;
text-align:center;
padding:18px;
}

.card-header h3{
margin:0;
font-weight:bold;
}

.card-body{
padding:30px;
}

.form-label{
font-weight:600;
color:#0d1b2a;
}

.form-control{
height:48px;
border-radius:8px;
}

.form-control:focus{
box-shadow:0 0 8px rgba(25,135,84,0.3);
}

.btn-login{
height:50px;
font-size:16px;
font-weight:bold;
}

/* Footer */

.footer{
background:rgba(0,0,0,0.75);
color:white;
text-align:center;
padding:20px;
margin-top:40px;
}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark sticky-top">

<div class="container">

<a class="navbar-brand" href="index">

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
<a class="nav-link" href="index">
Home
</a>
</li>

<!-- Register Links -->

<li class="nav-item dropdown">

<a class="nav-link dropdown-toggle"
href="#"
role="button"
data-bs-toggle="dropdown">

Register

</a>

<ul class="dropdown-menu">

<li>
<a class="dropdown-item"
href="owner_register">

Owner Register

</a>
</li>

<li>
<a class="dropdown-item"
href="request_user_register">

Request User Register

</a>
</li>

</ul>

</li>

<!-- Login Links -->

<li class="nav-item dropdown">

<a class="nav-link dropdown-toggle"
href="#"
role="button"
data-bs-toggle="dropdown">

Login

</a>

<ul class="dropdown-menu">

<li>
<a class="dropdown-item"
href="owner_login">

Owner Login

</a>
</li>

<li>
<a class="dropdown-item"
href="request_user_login">

Request User Login

</a>
</li>

<li>
<a class="dropdown-item"
href="analyst_login">

Security Analyst Login

</a>
</li>

<li>
<a class="dropdown-item"
href="admin_login">

Admin Login

</a>
</li>

</ul>

</li>

</ul>

</div>

</div>

</nav>

<!-- Login Form -->

<div class="container login-container">

<div class="row justify-content-center">

<div class="col-md-5">

<div class="page-title">

<h1>Request User Login</h1>

<p>
Login to request encrypted images and download approved files
</p>

</div>

<div class="card">

<div class="card-header">

<h3>

<i class="fas fa-sign-in-alt"></i>
User Login

</h3>

</div>

<div class="card-body">

<form action="RequestUserLoginServlet"
method="post">

<div class="mb-3">

<label class="form-label">

Username

</label>

<input type="text"
name="username"
class="form-control"
placeholder="Enter Username"
required>

</div>

<div class="mb-4">

<label class="form-label">

Password

</label>

<input type="password"
name="password"
class="form-control"
placeholder="Enter Password"
required>

</div>

<button type="submit"
class="btn btn-success w-100 btn-login">

Login

</button>

</form>

<div class="text-center mt-3">

Don't have an account?

<a href="request_user_register">

Register Here

</a>

</div>

</div>

</div>

</div>

</div>

</div>

<!-- Footer -->

<div class="footer">

<h5>
Secure Image Encryption and Sharing System
</h5>

<p>
Hybrid Fibonacci - Tribonacci - SVD Encryption Technique
</p>

<p>
© 2026 All Rights Reserved
</p>

</div>

<script src=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
