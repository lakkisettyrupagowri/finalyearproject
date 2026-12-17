<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<%

Connection con =
DBConnection.getConnection();

ResultSet usersRs =
con.prepareStatement(
"select * from users")
.executeQuery();

ResultSet imagesRs =
con.prepareStatement(
"select * from images")
.executeQuery();

ResultSet requestsRs =
con.prepareStatement(
"select * from image_requests")
.executeQuery();

ResultSet reportsRs =
con.prepareStatement(
"select * from encryption_reports")
.executeQuery();

ResultSet downloadsRs =
con.prepareStatement(
"select * from download_history")
.executeQuery();

int totalUsers=0;
int totalImages=0;
int totalRequests=0;
int totalDownloads=0;

ResultSet c1=
con.prepareStatement(
"select count(*) from users")
.executeQuery();

if(c1.next())
totalUsers=c1.getInt(1);

ResultSet c2=
con.prepareStatement(
"select count(*) from images")
.executeQuery();

if(c2.next())
totalImages=c2.getInt(1);

ResultSet c3=
con.prepareStatement(
"select count(*) from image_requests")
.executeQuery();

if(c3.next())
totalRequests=c3.getInt(1);

ResultSet c4=
con.prepareStatement(
"select count(*) from download_history")
.executeQuery();

if(c4.next())
totalDownloads=c4.getInt(1);

%>


<!DOCTYPE html>
<html>
<head>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>


body{

background:
linear-gradient(
rgba(0,0,0,0.75),
rgba(0,0,0,0.75)
),
url("images/security_admin_bg.png");

background-size:cover;
background-position:center;
background-repeat:no-repeat;
background-attachment:fixed;

font-family:'Segoe UI',sans-serif;

min-height:100vh;

display:flex;
flex-direction:column;
}

.navbar{

background:
rgba(0,0,0,0.85)!important;
}

.content{

margin-left:250px;

padding-top:90px;

padding-left:30px;

padding-right:30px;

flex:1;
}

.page-title{

color:white;

font-size:40px;

font-weight:bold;

text-align:center;

margin-bottom:35px;

text-shadow:2px 2px 10px black;
}

.card-glass{

background:#ffffff;

border-radius:15px;

padding:25px;

text-align:center;

height:180px;

box-shadow:
0px 5px 15px rgba(0,0,0,0.3);

transition:0.3s;
}

.card-glass:hover{

transform:translateY(-5px);
}

.card-glass h5{

color:#212529;

font-weight:bold;
}

.metric{

font-size:42px;

font-weight:bold;

color:#dc3545;
}


.section-title{

color:white;

font-size:28px;

font-weight:bold;

margin-top:25px;

margin-bottom:15px;
}

.table{

background:white;
}
.sidebar{

position:fixed;

top:56px;

left:0;

width:250px;

height:100%;

background:blue;

padding-top:20px;

overflow-y:auto;
}

.sidebar h4{

color:white;

font-weight:bold;
}

.sidebar a{

display:block;

padding:12px 20px;

color:white;

text-decoration:none;

transition:0.3s;
}

.sidebar a:hover{

background:#bb2d3b;

padding-left:25px;
}

.main-content{

margin-left:250px;

padding-top:90px;

padding-left:25px;

padding-right:25px;
}


.footer{

margin-left:250px;

background:#000;

color:white;

text-align:center;

padding:20px;

margin-top:auto;
}

</style>
</head>

<body>
    <nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="#">

<i class="fas fa-user-shield"></i>

Admin Panel

</a>

<div class="ms-auto">

<a href="index"
class="btn btn-outline-light me-2">

Home

</a>

<a href="admin_login"
class="btn btn-danger">

Logout

</a>

</div>

</div>

</nav>

<div class="sidebar">

<h4 class="text-center">
ADMIN
</h4>

<a href="admin_dashboard">
<i class="fas fa-home"></i>
 Dashboard
</a>

<a href="pending_users">
<i class="fas fa-user-clock"></i>
 Pending Users
</a>

<a href="admin_view_users">
<i class="fas fa-users"></i>
 Users
</a>

<a href="admin_view_images">
<i class="fas fa-images"></i>
 Images
</a>

<a href="admin_view_requests">
<i class="fas fa-paper-plane"></i>
 Requests
</a>
    
<a href="admin_download_history">
<i class="fas fa-paper-plane"></i>
 Download History
</a>

<a href="admin_view_reports">
<i class="fas fa-chart-line"></i>
 Reports
</a>

<a href="admin_login">
<i class="fas fa-sign-out-alt"></i>
 Logout
</a>

</div>

<div class="container content">

<h2 class="page-title">

System Administration Dashboard

</h2>
    <div class="row">

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Total Users</h5>

<div class="metric">

<%=totalUsers%>

</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Total Images</h5>

<div class="metric">

<%=totalImages%>

</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Total Requests</h5>

<div class="metric">

<%=totalRequests%>

</div>

</div>

</div>

<div class="col-md-3">

<div class="card-glass text-center">

<h5>Total Downloads</h5>

<div class="metric">

<%=totalDownloads%>

</div>

</div>

</div>

</div>

</div>


</div>

</body>
<div class="footer">

© 2026 Secure Image Encryption and Sharing System

<br>

Hybrid Fibonacci - Tribonacci - SVD Encryption Technique

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</html>