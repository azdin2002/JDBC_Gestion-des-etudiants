<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ page import="com.ecole.model.Etudiant" %>

<html>
<head>
    <title>Modifier Étudiant</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<%
    Etudiant e = (Etudiant) request.getAttribute("etudiant");
%>

<h2 class="mb-4">Modifier étudiant</h2>

<form action="EtudiantServlet" method="post" class="card p-4 shadow">
    <input type="hidden" name="action" value="update">

    <div class="mb-3">
        <label class="form-label">ID</label>
        <input type="number" name="id" class="form-control"
               value="<%= e.getId() %>" readonly>
    </div>

    <div class="mb-3">
        <label class="form-label">Nom</label>
        <input type="text" name="nom" class="form-control"
               value="<%= e.getNom() %>" required>
    </div>

    <div class="mb-3">
        <label class="form-label">Moyenne</label>
        <input type="number" step="0.01" name="moyenne" class="form-control"
               value="<%= e.getMoyenne() %>" required>
    </div>

    <button class="btn btn-primary">Modifier</button>
    <a href="EtudiantServlet" class="btn btn-secondary">Annuler</a>
</form>

</body>
</html>