<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.espe.model.Ropa" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Ropa</title>
</head>
<body>
<h2>Lista de Ropa</h2>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
    </tr>
    <%
        List<Ropa> listaRopa = (List<Ropa>) request.getAttribute("listaRopa");
        if (listaRopa != null) {
            for (Ropa r : listaRopa) {
    %>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getNombre() %></td>
        <td><%= r.getPrecio() %></td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>
