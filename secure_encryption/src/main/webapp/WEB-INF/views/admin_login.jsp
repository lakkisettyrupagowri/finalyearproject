<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Admin Login</title>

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
rgba(0,0,0,0.70),
rgba(0,0,0,0.70)
),
url("images/security_admin_bg.png");

}

.login-card{

max-width:450px;

margin:120px auto;

background:
rgba(255,255,255,0.15);

backdrop-filter:blur(15px);

padding:30px;

border-radius:20px;

box-shadow:
0px 8px 25px rgba(0,0,0,0.4);

color:white;
}

.login-title{

text-align:center;

font-weight:bold;

margin-bottom:25px;
}

.form-label{

font-weight:bold;
}

</style>

</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="index">

<i class="fas fa-shield-alt"></i>

Secure Image System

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

<div class="container">

<div class="login-card">

<h3 class="login-title">

<i class="fas fa-user-shield"></i>

Admin Login

</h3>

<form action="AdminLoginServlet"
method="post">

<div class="mb-3">

<label class="form-label">

Username

</label>

<input type="text"
name="username"
class="form-control"
placeholder="Enter Admin Username"
required>

</div>

<div class="mb-3">

<label class="form-label">

Password

</label>

<input type="password"
name="password"
class="form-control"
placeholder="Enter Admin Password"
required>

</div>

<button class="btn btn-danger w-100">

<i class="fas fa-sign-in-alt"></i>

Login

</button>

</form>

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
