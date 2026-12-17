<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="dao.DBConnection"%>
<%@page import="com.example.hybridimageencryption.entity.User"%>

<%
User user =
(User)session.getAttribute("requestUser");
int requestsSent = 0;
int approvedRequests = 0;
int downloads = 0;

try
{
    Connection con =
    DBConnection.getConnection();

    /* Total Requests Sent */

    PreparedStatement ps1 =
    con.prepareStatement(
    "select count(*) from image_requests where requester_id=?");

    ps1.setInt(
    1,
    user.getUserId());

    ResultSet rs1 =
    ps1.executeQuery();

    if(rs1.next())
    {
        requestsSent =
        rs1.getInt(1);
    }

    /* Approved Requests */

    PreparedStatement ps2 =
    con.prepareStatement(
    "select count(*) from image_requests "
    + "where requester_id=? "
    + "and request_status='Approved'");

    ps2.setInt(
    1,
    user.getUserId());

    ResultSet rs2 =
    ps2.executeQuery();

    if(rs2.next())
    {
        approvedRequests =
        rs2.getInt(1);
    }

    /* Downloads */

    PreparedStatement ps3 =
    con.prepareStatement(
    "select count(*) from download_history "
    + "where requester_id=?");

    ps3.setInt(
    1,
    user.getUserId());

    ResultSet rs3 =
    ps3.executeQuery();

    if(rs3.next())
    {
        downloads =
        rs3.getInt(1);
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

<title>Request User Dashboard</title>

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

background:rgba(25,135,84,0.95);

padding-top:20px;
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

background:#157347;

padding-left:25px;
}

/* Content */

.content{

margin-left:250px;

padding:90px 30px 30px;

flex:1;
}

.page-title{

color:white;

font-weight:bold;

margin-bottom:25px;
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

color:#198754;
}

/* Welcome Card */

.welcome-card{

background:rgba(255,255,255,0.95);

border-radius:15px;

box-shadow:0px 8px 25px rgba(0,0,0,0.3);
}

/* Footer */

.footer{

margin-left:250px;

background:rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:20px;

margin-top:auto;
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

<a href="request_user_login"
class="btn btn-danger">

Logout

</a>

</div>

</div>

</nav>

<!-- Sidebar -->

<div class="sidebar">

<h4>

<i class="fas fa-user"></i>
REQUEST USER

</h4>

<a href="request_user_dashboard">

<i class="fas fa-home"></i>
Dashboard

</a>

<a href="browse_images">

<i class="fas fa-images"></i>
Browse Images

</a>

<a href="request_status">

<i class="fas fa-paper-plane"></i>
Request Status

</a>

<a href="download_history">

<i class="fas fa-download"></i>
Download History

</a>

<a href="request_user_login">

<i class="fas fa-sign-out-alt"></i>
Logout

</a>

</div>

<!-- Content -->

<div class="content">

<h2 class="page-title">

<i class="fas fa-tachometer-alt"></i>
Request User Dashboard

</h2>

<div class="row">

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-paper-plane text-primary"></i>

<h2>
<%=requestsSent%>
</h2>

</div>

</div>

</div>

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-check-circle text-success"></i>

<h2>
<%=approvedRequests%>
</h2>

</div>

</div>

</div>

<div class="col-md-4 mb-4">

<div class="card dashboard-card">

<div class="card-body text-center">

<i class="fas fa-download text-danger"></i>

<h2>
<%=downloads%>
</h2>

</div>

</div>

</div>

</div>

<div class="card welcome-card mt-3">

<div class="card-body">

<h3>

Welcome Request User

</h3>

<p>

Browse available encrypted images, send access requests,
enter access keys provided by image owners, and securely
download approved images.

</p>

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
