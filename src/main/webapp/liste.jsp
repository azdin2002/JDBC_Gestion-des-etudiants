<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecole.model.Etudiant" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Étudiants</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2 class="mb-4">Liste des étudiants</h2>

<a href="add.jsp" class="btn btn-success mb-3">+ Ajouter Étudiant</a>

<table class="table table-bordered table-striped">
    <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Moyenne</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<Etudiant> etudiants = (List<Etudiant>) request.getAttribute("etudiants");
        if (etudiants != null) {
            for (Etudiant e : etudiants) {
    %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getNom() %></td>
            <td><%= e.getMoyenne() %></td>
            <td>
                <a class="btn btn-warning btn-sm"
                   href="EtudiantServlet?action=edit&id=<%= e.getId() %>">Modifier</a>
                <a class="btn btn-danger btn-sm"
                   href="EtudiantServlet?action=delete&id=<%= e.getId() %>"
                   onclick="return confirm('Supprimer cet étudiant ?');">Supprimer</a>
            </td>
        </tr>
    <%
            }
        }
    %>
    </tbody>
</table>

</body>
</html>