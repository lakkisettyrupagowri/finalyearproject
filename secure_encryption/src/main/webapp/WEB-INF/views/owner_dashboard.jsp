<%@page import="java.sql.*"%>
<%@page import="dao.DBConnection"%>

<%
int totalImages = 0;
int totalUsers = 0;
int totalRequests = 0;

try
{
Connection con =
DBConnection.getConnection();

Statement st =
con.createStatement();

ResultSet rs1 =
st.executeQuery(
"select count(*) from images");

if(rs1.next())
{
    totalImages = rs1.getInt(1);
}

ResultSet rs2 =
st.executeQuery(
"select count(*) from users");

if(rs2.next())
{
    totalUsers = rs2.getInt(1);
}

ResultSet rs3 =
st.executeQuery(
"select count(*) from image_requests");

if(rs3.next())
{
    totalRequests = rs3.getInt(1);
}

}
catch(Exception e)
{
e.printStackTrace();
}
%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Owner Dashboard</title>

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
url("images/security_owner.png");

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
background:#0d1b2a !important;
box-shadow:0px 2px 10px rgba(0,0,0,0.4);
}

.navbar-brand{
font-size:24px;
font-weight:bold;
}

/* Sidebar */

.sidebar{

position:fixed;

top:56px;

left:0;

width:250px;

height:100%;

background:rgba(13,27,42,0.95);

padding-top:20px;

overflow-y:auto;
}

.sidebar h4{

color:white;

text-align:center;

margin-bottom:25px;

font-weight:bold;
}

.sidebar a{

display:block;

padding:14px 20px;

color:white;

text-decoration:none;

margin:5px 10px;

border-radius:8px;

transition:0.3s;
}

.sidebar a:hover{

background:#0d6efd;

padding-left:25px;
}

/* Content */

.content{

margin-left:250px;

padding:90px 30px 30px;
}

.page-title{

color:white;

font-weight:bold;

margin-bottom:30px;
}

/* Cards */

.dashboard-card{

background:rgba(255,255,255,0.95);

border:none;

border-radius:15px;

box-shadow:0px 8px 25px rgba(0,0,0,0.3);

transition:0.3s;
}

.dashboard-card:hover{

transform:translateY(-8px);
}

.dashboard-card i{

font-size:50px;

margin-bottom:15px;
}

.dashboard-card h5{

font-weight:bold;

color:#0d1b2a;
}

.dashboard-card h2{

font-size:40px;

font-weight:bold;

color:#0d6efd;
}

/* Footer */

.footer{

margin-left:250px;

background:rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:20px;

margin-top:auto;

font-size:16px;
}

</style>

</head>

<body>

<!-- Navbar -->

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand"
href="#">

<i class="fas fa-shield-alt"></i>
Secure Image System

</a>

<div class="ms-auto">

<a href="index"
class="btn btn-outline-light me-2">

Home

</a>

<a href="owner_login"
class="btn btn-danger">

Logout

</a>

</div>

</div>

</nav>

<!-- Sidebar -->

<div class="sidebar">

<h4>

<i class="fas fa-user-shield"></i>
OWNER

</h4>

<a href="owner_dashboard">

<i class="fas fa-home"></i>
Dashboard

</a>

<a href="upload_image">

<i class="fas fa-upload"></i>
Upload Image

</a>

<a href="my_images">

<i class="fas fa-images"></i>
My Images

</a>

<a href="incoming_requests">

<i class="fas fa-envelope"></i>
Incoming Requests

</a>

<a href="owner_login">

<i class="fas fa-sign-out-alt"></i>
Logout

</a>

</div>

<!-- Main Content -->

<div class="content">

<h2 class="page-title">

Owner Dashboard

</h2>

<div class="row">

<!-- Total Images -->

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-images text-primary"></i>

<h5>Total Images</h5>

<h2>

<%=totalImages%>

</h2>

</div>

</div>

</div>

<!-- Total Users -->

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-users text-success"></i>

<h5>Total Users</h5>

<h2>

<%=totalUsers%>

</h2>

</div>

</div>

</div>

<!-- Total Requests -->

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-clock text-danger"></i>

<h5>Image Requests</h5>

<h2>

<%=totalRequests%>

</h2>

</div>

</div>

</div>

</div>

<!-- Welcome Card -->

<div class="card dashboard-card mt-3">

<div class="card-body">

<h3>

Welcome Owner

</h3>

<p>

Manage image uploads, encryption keys,
image requests and secure downloads
through this dashboard.

</p>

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
