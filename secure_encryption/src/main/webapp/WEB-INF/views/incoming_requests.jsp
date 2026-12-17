<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Incoming Requests</title>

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
}

.sidebar h4{

color:white;

text-align:center;

margin-bottom:25px;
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

flex:1;
}

.page-title{

color:white;

font-weight:bold;

margin-bottom:25px;
}

/* Table Card */

.table-card{

background:rgba(255,255,255,0.96);

border-radius:15px;

padding:20px;

box-shadow:0px 8px 25px rgba(0,0,0,0.3);
}

.table th{

background:#0d6efd;

color:white;

text-align:center;
}

.table td{

vertical-align:middle;

text-align:center;
}

.status-pending{

color:#dc3545;

font-weight:bold;
}

.status-approved{

color:#198754;

font-weight:bold;
}

.btn{
font-weight:bold;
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

<a class="navbar-brand" href="#">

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


<a href="owner_login">

<i class="fas fa-sign-out-alt"></i>
Logout

</a>

</div>

<!-- Content -->

<div class="content">

<h2 class="page-title">

<i class="fas fa-envelope-open-text"></i>
Incoming Requests

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<tr>

<th>Request ID</th>

<th>Image Name</th>

<th>Requester</th>

<th>Status</th>

<th>Approve</th>

<th>Generate Key</th>

</tr>

<c:forEach var="r" items="${requests}">

<tr>

<td>

${r.requestId}

</td>

<td>

${r.imageName}

</td>

<td>

${r.requesterName}

</td>

<td>

<span class="<c:choose><c:when test="${r.requestStatus eq 'APPROVED'}">status-approved</c:when><c:otherwise>status-pending</c:otherwise></c:choose>">

${r.requestStatus}

</span>

</td>

<td>

<a href="ApproveRequestServlet?requestId=${r.requestId}"
class="btn btn-success">

<i class="fas fa-check-circle"></i>
Approve

</a>

</td>

<td>

<a href="GenerateAccessKeyServlet?requestId=${r.requestId}"
class="btn btn-primary">

<i class="fas fa-key"></i>
Generate Key

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

</div>

<!-- Footer -->

<div class="footer">

� 2026 Secure Image Encryption and Sharing System

<br>

Hybrid Fibonacci - Tribonacci - SVD Encryption Technique

</div>

<script src=
"https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>
