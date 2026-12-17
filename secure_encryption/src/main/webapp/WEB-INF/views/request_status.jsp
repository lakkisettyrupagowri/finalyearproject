<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Request Status</title>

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

/* Table Card */

.table-card{

background:rgba(255,255,255,0.96);

border-radius:15px;

padding:20px;

box-shadow:0px 8px 25px rgba(0,0,0,0.3);
}

.table th{

background:#198754;

color:white;

text-align:center;
}

.table td{

vertical-align:middle;

text-align:center;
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

<i class="fas fa-paper-plane"></i>
 My Image Requests

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<thead>

<tr>

<th>Request ID</th>

<th>Image Name</th>

<th>Owner</th>

<th>Status</th>

<th>Actions</th>

</tr>

</thead>

<tbody>

<c:forEach var="r" items="${requests}">

<tr>

<td>
${r.requestId}
</td>

<td>
${r.imageName}
</td>

<td>
${r.ownerName}
</td>

<td>

<c:choose>
<c:when test="${r.requestStatus eq 'PENDING'}">

<span class="badge bg-warning text-dark">
Pending
</span>

</c:when>
<c:when test="${r.requestStatus eq 'APPROVED'}">

<span class="badge bg-success">
Approved
</span>

</c:when>
<c:otherwise>

<span class="badge bg-danger">
Rejected
</span>

</c:otherwise>
</c:choose>

</td>

<td>

<c:choose>
<c:when test="${r.requestStatus eq 'APPROVED'}">

<a href="enter_access_key?requestId=${r.requestId}&imageId=${r.imageId}"
class="btn btn-primary btn-sm">

<i class="fas fa-key"></i>
 Enter Key

</a>

<br><br>

<a href="DownloadEncryptedServlet?imageId=${r.imageId}"
class="btn btn-warning btn-sm">

<i class="fas fa-download"></i>
 Encrypted Image

</a>

</c:when>
<c:when test="${r.requestStatus eq 'REJECTED'}">

<a href="DownloadEncryptedServlet?imageId=${r.imageId}"
class="btn btn-danger btn-sm">

<i class="fas fa-download"></i>
 Encrypted Image

</a>

</c:when>
<c:otherwise>

<span class="text-secondary">

Waiting for Approval

</span>

</c:otherwise>
</c:choose>

</td>

</tr>

</c:forEach>

</tbody>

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