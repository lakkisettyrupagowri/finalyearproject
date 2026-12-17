<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Security Analyst Login</title>

<link href=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<link rel="stylesheet"
href=
"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
}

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

display:flex;
flex-direction:column;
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

/* Login Container */

.login-container{

flex:1;

display:flex;

justify-content:center;

align-items:center;

padding:40px 15px;
}

/* Card */

.login-card{

width:100%;
max-width:450px;

background:
rgba(255,255,255,0.12);

backdrop-filter:blur(15px);

border-radius:20px;

padding:30px;

box-shadow:
0px 8px 30px rgba(0,0,0,0.4);

color:white;
}

.login-card h3{

font-weight:bold;

text-align:center;

margin-bottom:25px;
}

.form-label{

font-weight:600;
}

.form-control{

border-radius:10px;

padding:12px;
}

.btn-login{

background:#212529;

border:none;

font-weight:bold;

padding:12px;

border-radius:10px;
}

.btn-login:hover{

background:#000;
}

/* Footer */

.footer{

background:
rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:15px;
}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark">

<div class="container">

<a class="navbar-brand" href="index">

<i class="fas fa-shield-alt"></i>

Secure Image System

</a>

<button class="navbar-toggler"
type="button"
data-bs-toggle="collapse"
data-bs-target="#menu">

<span class="navbar-toggler-icon">
</span>

</button>

<div class="collapse navbar-collapse"
id="menu">

<ul class="navbar-nav ms-auto">

<li class="nav-item">

<a class="nav-link"
href="index">

Home

</a>

</li>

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

User Register

</a>

</li>

</ul>

</li>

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

User Login

</a>

</li>

<li>

<a class="dropdown-item"
href="analyst_login">

Analyst Login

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

<div class="login-container">

<div class="login-card">

<h3>

<i class="fas fa-user-secret"></i>

Security Analyst Login

</h3>

<form action="AnalystLoginServlet"
method="post">

<div class="mb-3">

<label class="form-label">

Username

</label>

<input type="text"
name="username"
class="form-control"
placeholder="Enter Analyst Username"
required>

</div>

<div class="mb-3">

<label class="form-label">

Password

</label>

<input type="password"
name="password"
class="form-control"
placeholder="Enter Password"
required>

</div>

<button class="btn btn-dark btn-login w-100">

<i class="fas fa-sign-in-alt"></i>

Login

</button>

</form>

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
