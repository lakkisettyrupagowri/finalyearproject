<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>User Registration</title>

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


/* Registration Section */

.register-container{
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
background:#0d6efd;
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
box-shadow:0 0 8px rgba(13,110,253,0.3);
}

.btn-register{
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

<script>



function validateForm()
{
    var fullname =
    document.getElementsByName("fullname")[0].value.trim();

    var mobile =
    document.getElementsByName("mobile")[0].value.trim();

    var password =
    document.getElementById("password").value;

    var confirmPassword =
    document.getElementById("confirmPassword").value;

    var namePattern =
    /^[A-Za-z ]{3,50}$/;

    if(!namePattern.test(fullname))
    {
        alert(
        "Full Name should contain only letters and spaces (3-50 characters)."
        );
        return false;
    }

    var mobilePattern =
    /^[6-9][0-9]{9}$/;

    if(!mobilePattern.test(mobile))
    {
        alert(
        "Enter a valid 10-digit mobile number."
        );
        return false;
    }

    if(password !== confirmPassword)
    {
        alert(
        "Password and Confirm Password must match."
        );
        return false;
    }

    return true;
}



</script>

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

<!-- Registration Form -->

<div class="container register-container">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="page-title">

<h1>User Registration</h1>

<p>
Create an account to request and download secure images
</p>

</div>

<div class="card">

<div class="card-header">

<h3>

<i class="fas fa-user-plus"></i>
User Registration

</h3>

</div>

<div class="card-body">

<form action="UserRegisterServlet"
method="post"
onsubmit="return validateForm()">

<div class="mb-3">

<label class="form-label">

Full Name

</label>

<input type="text"
name="fullname"
class="form-control"
placeholder="Enter Full Name"
required
pattern="[A-Za-z ]{3,50}"
title="Name should contain only letters and spaces (3-50 characters)">
</div>

<div class="mb-3">

<label class="form-label">

Email Address

</label>

<input type="email"
name="email"
class="form-control"
placeholder="Enter Email Address"
required>

</div>

<div class="mb-3">

<label class="form-label">

Mobile Number

</label>

<input type="text"
name="mobile"
class="form-control"
placeholder="Enter Mobile Number"
required
maxlength="10"
pattern="[6-9][0-9]{9}"
title="Enter a valid 10-digit mobile number">

</div>

<div class="mb-3">

<label class="form-label">

Username

</label>

<input type="text"
name="username"
class="form-control"
placeholder="Choose Username"
required
pattern="[A-Za-z0-9_]{4,20}"
title="Username must be 4-20 characters and contain only letters, numbers and underscore">

</div>

<div class="mb-3">

<label class="form-label">

Password

</label>

<input type="password"
name="password"
id="password"
class="form-control"
placeholder="Enter Password"
required
pattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=!]).{8,20}$"
title="Password must contain uppercase, lowercase, number, special character and be 8-20 characters long">

</div>

<div class="mb-4">

<label class="form-label">

Confirm Password

</label>

<input type="password"
id="confirmPassword"
class="form-control"
placeholder="Confirm Password"
required>
</div>

<button type="submit"
class="btn btn-primary w-100 btn-register">

Register Account

</button>

</form>

<div class="text-center mt-3">

Already have an account?

<a href="request_user_login">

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

</body>
</html>
