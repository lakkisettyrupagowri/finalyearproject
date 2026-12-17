<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<%

int imageId =
Integer.parseInt(
request.getParameter("imageId"));

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(
"select * from images where image_id=?");

ps.setInt(1,imageId);

ResultSet rs =
ps.executeQuery();

rs.next();

%>

<!DOCTYPE html>
<html>
<head>

<title>Send Request</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body>

<div class="container mt-5">

<div class="card">

<div class="card-header">

<h3>Request Image Access</h3>

</div>

<div class="card-body">

<form action="SendRequestServlet"
method="post">

<input type="hidden"
name="imageId"
value="<%=imageId%>">

<input type="hidden"
name="ownerId"
value="<%=rs.getInt("owner_id")%>">

<h4>

Image :

<%=rs.getString("image_name")%>

</h4>

<button class="btn btn-success">

Send Request

</button>

</form>

</div>

</div>

</div>

</body>
</html>