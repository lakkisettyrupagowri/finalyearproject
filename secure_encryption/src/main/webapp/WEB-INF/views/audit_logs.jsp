<%@ page import="java.sql.*"%>
<%@ page import="dao.DBConnection"%>

<!DOCTYPE html>
<html>
<head>

<title>Audit Logs</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body>

<div class="container mt-4">

<h2>Audit Logs</h2>

<table class="table table-striped">

<tr>

<th>ID</th>
<th>Username</th>
<th>Role</th>
<th>Activity</th>
<th>Time</th>

</tr>

<%

Connection con =
DBConnection.getConnection();

PreparedStatement ps =
con.prepareStatement(

"select * from audit_logs "
+"order by log_id desc");

ResultSet rs =
ps.executeQuery();

while(rs.next())
{

%>

<tr>

<td><%=rs.getInt("log_id")%></td>

<td>
<%=rs.getString("username")%>
</td>

<td>
<%=rs.getString("role")%>
</td>

<td>
<%=rs.getString("activity")%>
</td>

<td>
<%=rs.getTimestamp("activity_time")%>
</td>

</tr>

<%
}
%>

</table>

</div>

</body>
</html>