<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Owner Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

body{
background:#f4f6f9;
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

/* Header */

body{

background:
linear-gradient(
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_owner.png");

background-size:cover;
background-position:center;
background-repeat:no-repeat;
background-attachment:fixed;

min-height:100vh;

font-family:'Segoe UI',sans-serif;
}

/* Remove header-banner completely */

.register-container{
padding-top:120px;
padding-bottom:80px;
}

.header-banner h1{
font-size:42px;
font-weight:bold;
}

.header-banner p{
font-size:18px;
}

/* Registration Card */

.register-card{
margin-top:-60px;
position:relative;
z-index:100;
}

.card{
border:none;
border-radius:15px;
box-shadow:0px 4px 20px rgba(0,0,0,0.15);
}

.card-header{
background:#0d6efd;
color:white;
border-radius:15px 15px 0px 0px !important;
}

.form-control{
height:50px;
}

.btn-register{
height:50px;
font-weight:bold;
}

/* Footer */

.footer{
background:#0d1b2a;
color:white;
padding:20px;
margin-top:60px;
text-align:center;
}

/* Responsive */

@media(max-width:768px){

.header-banner{
height:220px;
}

.header-banner h1{
font-size:30px;
}

}
.form-label{
font-weight:600;
color:#0d1b2a;
margin-bottom:6px;
}

.form-control{
height:48px;
border-radius:8px;
}

.form-control:focus{
box-shadow:0 0 8px rgba(13,110,253,0.3);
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

<!-- Header -->

<div class="header-banner">

<h1>
Owner Registration
</h1>

<p>
Create an Owner Account to Upload, Encrypt and Share Images Securely
</p>

</div>

<!-- Registration Form -->

<div class="container register-card">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="card">

<div class="card-header text-center">

<h3>
<i class="fas fa-user-plus"></i>
 Owner Registration
</h3>

</div>

<div class="card-body p-4">

<form action="OwnerRegisterServlet" method="post">

<div class="mb-3">

<label class="form-label fw-bold">
Full Name
</label>

<input type="text"
name="fullname"
class="form-control"
placeholder="Enter Full Name"
required
pattern="[A-Za-z ]{3,50}"
title="Name should contain only letters and spaces">

</div>

<div class="mb-3">

<label class="form-label fw-bold">
Email Address
</label>

<input type="email"
name="email"
class="form-control"
placeholder="Enter Email Address"
required>

</div>

<div class="mb-3">

<label class="form-label fw-bold">
Mobile Number
</label>

<input type="text"
name="mobile"
class="form-control"
placeholder="Enter Mobile Number"
required
pattern="[6-9][0-9]{9}"
maxlength="10"
title="Enter valid 10 digit mobile number">

</div>

<div class="mb-3">

<label class="form-label fw-bold">
Username
</label>

<input type="text"
name="username"
class="form-control"
placeholder="Choose Username"
required
pattern="[A-Za-z0-9_]{4,20}"
title="4-20 characters. Letters, numbers and underscore only">

</div>

<div class="mb-3">

<label class="form-label fw-bold">
Password
</label>

<input type="password"
name="password"
id="password"
class="form-control"
placeholder="Enter Password"
required
pattern="^(?=.*[A-Z])(?=.*[a-z])(?=.*\d)(?=.*[@#$%^&+=!]).{8,20}$"
title="Must contain uppercase, lowercase, number and special character">

</div>

<div class="mb-4">

<label class="form-label fw-bold">
Confirm Password
</label>

<input type="password"
id="confirmPassword"
class="form-control"
placeholder="Re-enter Password"
required>

</div>

<button type="submit"
class="btn btn-primary w-100">

Register Account

</button>

</form>

<div class="text-center mt-3">

Already have an account?

<a href="owner_login">

Login Here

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
<script>

document.querySelector("form").addEventListener("submit",function(e){

let password =
document.getElementById("password").value;

let confirmPassword =
document.getElementById("confirmPassword").value;

if(password !== confirmPassword){

alert("Password and Confirm Password must match");

e.preventDefault();

}

});

</script>

</body>
</html>