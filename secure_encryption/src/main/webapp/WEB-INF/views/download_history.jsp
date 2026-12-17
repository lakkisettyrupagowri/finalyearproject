<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Download History</title>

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

background:rgba(255,255,255,0.97);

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

text-align:center;

vertical-align:middle;
}

.table tbody tr:hover{

background:#f8f9fa;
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

<a href="request_status">

<i class="fas fa-paper-plane"></i>
 Request Status

</a>

<a href="request_user_login">

<i class="fas fa-sign-out-alt"></i>
 Logout

</a>

</div>

<!-- Content -->

<div class="content">

<h2 class="page-title">

<i class="fas fa-download"></i>
 Download History

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<thead>

<tr>

<th>Download ID</th>

<th>Image ID</th>

<th>Requester ID</th>

<th>Download Type</th>

<th>Download Date</th>

</tr>

</thead>

<tbody>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select * "
+
"from download_history "
+
"order by id desc");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{
%>

<tr>

<td>

<%=rs.getInt("id")%>

</td>

<td>

<%=rs.getInt("image_id")%>

</td>

<td>

<%=rs.getInt("requester_id")%>

</td>

<td>

<%=rs.getString("download_type")%>

</td>

<td>

<%=rs.getTimestamp("download_date")%>

</td>

</tr>

<%
}
%>

</tbody>

</table>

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