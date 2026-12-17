<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>
<html>
<head>

<title>Manage Requests</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body>

<div class="container mt-4">

<h2>All Requests</h2>

<table class="table table-bordered">

<tr>

<th>ID</th>

<th>Image ID</th>

<th>Owner</th>

<th>Requester</th>

<th>Status</th>

<th>Date</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select * from image_requests");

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
<%=rs.getInt("image_id")%>
</td>

<td>
<%=rs.getInt("owner_id")%>
</td>

<td>
<%=rs.getInt("requester_id")%>
</td>

<td>
<%=rs.getString("request_status")%>
</td>

<td>
<%=rs.getTimestamp("request_date")%>
</td>

</tr>

<%
}
%>

</table>

</div>

</body>
</html>