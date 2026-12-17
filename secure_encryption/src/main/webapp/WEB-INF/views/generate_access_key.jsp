<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>
<html>
<head>

<title>Generated Keys</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body>

<div class="container mt-4">

<div class="card">

<div class="card-header bg-primary text-white">

<h3>Generated Access Keys</h3>

</div>

<div class="card-body">

<table class="table table-bordered">

<tr>

<th>Request ID</th>
<th>Access Key</th>
<th>Status</th>
<th>Generated Date</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select * from access_keys");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

%>

<tr>

<td><%=rs.getInt("request_id")%></td>

<td>
<b>
<%=rs.getString("access_key")%>
</b>
</td>

<td>
<%=rs.getString("key_status")%>
</td>

<td>
<%=rs.getTimestamp("generated_date")%>
</td>

</tr>

<%
}
%>

</table>

</div>

</div>

</div>

</body>
</html>