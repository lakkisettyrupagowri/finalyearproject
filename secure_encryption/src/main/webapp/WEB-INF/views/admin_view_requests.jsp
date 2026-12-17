<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="java.sql.*" %>
<%@ page import="dao.DBConnection" %>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Image Access Requests</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

body{

background:
linear-gradient(
rgba(0,0,0,0.70),
rgba(0,0,0,0.70)
),
url("images/security_admin_bg.png");

background-size:cover;
background-position:center;
background-attachment:fixed;

font-family:'Segoe UI',sans-serif;
}

.navbar{
background:#7a0000 !important;
}

.sidebar{

position:fixed;

top:56px;

left:0;

width:250px;

height:100%;

background:
rgba(122,0,0,0.95);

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

background:#dc3545;

padding-left:25px;
}

.content{

margin-left:250px;

padding:90px 25px;
}

.page-title{

color:white;

font-weight:bold;

margin-bottom:25px;
}

.table-card{

background:
rgba(255,255,255,0.95);

border-radius:15px;

padding:20px;

box-shadow:
0px 8px 25px rgba(0,0,0,0.3);
}

.table th{

background:#dc3545;

color:white;

text-align:center;
}

.table td{

vertical-align:middle;

text-align:center;
}

.footer{

margin-left:250px;

background:
rgba(0,0,0,0.85);

color:white;

text-align:center;

padding:20px;

margin-top:20px;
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

<h4>

<i class="fas fa-user-shield"></i>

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
All Users

</a>

<a href="admin_view_images">

<i class="fas fa-images"></i>
All Images


<a href="admin_view_reports">

<i class="fas fa-chart-line"></i>
Reports

</a>



<a href="admin_login">

<i class="fas fa-sign-out-alt"></i>
Logout

</a>

</div>

<div class="content">

<h2 class="page-title">

Image Access Requests

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<thead>

<tr>

<th>Request ID</th>

<th>Image Name</th>

<th>Requester</th>

<th>Owner</th>

<th>Status</th>

<th>Request Date</th>

</tr>

</thead>

<tbody>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select r.*, "
+
"i.image_name, "
+
"u1.full_name requester, "
+
"u2.full_name owner "
+
"from image_requests r "
+
"join images i "
+
"on r.image_id=i.image_id "
+
"join users u1 "
+
"on r.requester_id=u1.user_id "
+
"join users u2 "
+
"on r.owner_id=u2.user_id");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

%>

<tr>

<td>
<%=rs.getInt("request_id")%>
</td>

<td>
<%=rs.getString("image_name")%>
</td>

<td>
<%=rs.getString("requester")%>
</td>

<td>
<%=rs.getString("owner")%>
</td>

<td>

<%

String status =
rs.getString(
"request_status");

if("APPROVED".equalsIgnoreCase(status))
{
%>

<span class="badge bg-success">

Approved

</span>

<%
}
else if("PENDING".equalsIgnoreCase(status))
{
%>

<span class="badge bg-warning text-dark">

Pending

</span>

<%
}
else
{
%>

<span class="badge bg-danger">

Rejected

</span>

<%
}
%>

</td>

<td>
<%=rs.getTimestamp("request_date")%>
</td>

</tr>

<%
}
%>

</tbody>

</table>

</div>

</div>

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
