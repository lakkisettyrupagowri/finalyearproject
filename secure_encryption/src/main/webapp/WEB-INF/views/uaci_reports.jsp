<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>UACI Report</title>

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
rgba(0,0,0,0.65),
rgba(0,0,0,0.65)
),
url("images/security_analyst_bg.png");

}

</style>

</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top">

<div class="container-fluid">

<a class="navbar-brand" href="#">

<i class="fas fa-user-secret"></i>

Security Analyst

</a>

<div class="ms-auto">

<a href="analyst_dashboard"
class="btn btn-outline-light me-2">

Dashboard

</a>

<a href="index"
class="btn btn-outline-light me-2">

Home

</a>

<a href="analyst_login"
class="btn btn-danger">

Logout

</a>

</div>

</div>

</nav>

<div class="container content">

<h2 class="page-title">

UACI Analysis Report

</h2>

<div class="table-card">

<table class="table table-bordered table-hover">

<tr>

<th>Image ID</th>

<th>UACI (%)</th>

<th>Status</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select image_id,uaci "
+
"from encryption_reports");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

double uaci =
rs.getDouble("uaci");

%>

<tr>

<td>
<%=rs.getInt("image_id")%>
</td>

<td>
<%=uaci%>
</td>

<td>

<%

if(uaci >= 30)
{
%>

<span class="badge bg-success">

Excellent

</span>

<%
}
else
{
%>

<span class="badge bg-danger">

Needs Improvement

</span>

<%
}
%>

</td>

</tr>

<%
}
%>

</table>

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
