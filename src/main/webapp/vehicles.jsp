<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.codegnan.model.Vehicle" %>
<!DOCTYPE html>
<html>
<head>
<title>Vehicles</title>
<style>
body{
    background:#f4f6f9;
    font-family:Segoe UI;
    padding:30px;
}
h1{text-align:center;}
table{
    width:85%;
    margin:auto;
    border-collapse:collapse;
    background:white;
    box-shadow:0 15px 30px rgba(0,0,0,.15);
}
th{
    background:#343a40;
    color:white;
    padding:12px;
}
td{
    padding:10px;
    text-align:center;
}
tr:hover{background:#e3f2fd;}
button{
    padding:6px 12px;
    border:none;
    border-radius:4px;
    cursor:pointer;
}
.edit{background:#ffc107;}
.delete{background:#dc3545;color:white;}
.edit:hover{transform:scale(1.1);}
.delete:hover{background:#b71c1c;}
a{
    margin:15px;
    display:inline-block;
    text-decoration:none;
    font-weight:bold;
}
</style>
</head>
<body>

<h1>Vehicle Dashboard</h1>

<table border="1">
<tr>
<th>ID</th>
<th>Vehicle Number</th>
<th>Vehicle Type</th>
<th>Model</th>
<th>Owner</th>
<th>Price</th>

<% if("admin".equals(session.getAttribute("role"))){ %>
<th>Actions</th>
<% } %>
</tr>

<%
List<Vehicle> vehicles = (List<Vehicle>) request.getAttribute("vehicles");
for(Vehicle v : vehicles){
%>
<tr>
<td><%=v.getVehicleId()%></td>
<td><%=v.getVehicleNumber()%></td>
<td><%=v.getVehicleType()%></td>
<td><%=v.getModel()%></td>
<td><%=v.getOwnerName()%></td>
<td><%=v.getPrice()%></td>

<% if("admin".equals(session.getAttribute("role"))){ %>
<td>
<form action="edit-vehicle" method="get" style="display:inline">
    <input type="hidden" name="vehicleId" value="<%=v.getVehicleId()%>">
    <button class="edit">Edit</button>
</form>

<form action="delete-vehicle" method="post" style="display:inline">
    <input type="hidden" name="vehicleId" value="<%=v.getVehicleId()%>">
    <button class="delete">Delete</button>
</form>
</td>
<% } %>
</tr>
<% } %>
</table>

<center>
<% if("admin".equals(session.getAttribute("role"))){ %>
<a href="add-vehicle">➕ Add Vehicle</a>
<% } %>
<a href="logout">🚪 Logout</a>
</center>

</body>
</html>