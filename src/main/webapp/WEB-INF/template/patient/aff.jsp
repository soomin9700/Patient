
<%@ page import="main.java.model.Patient" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%!
    public String esc(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    Patient patient = (Patient) request.getAttribute("patient");

    String dateNaissance = "";
    if (patient != null && patient.getDateNaissance() != null) {
        dateNaissance = new SimpleDateFormat("dd/MM/yyyy")
                            .format(patient.getDateNaissance());
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détails du patient</title>
</head>
<body>

    <h1>Détails du patient</h1>

    <% if (patient != null) { %>

        <p><strong>ID :</strong> <%= patient.getId() %></p>
        <p><strong>Nom :</strong> <%= esc(patient.getNom()) %></p>
        <p><strong>Prénom :</strong> <%= esc(patient.getPrenom()) %></p>
        <p><strong>Date de naissance :</strong> <%= dateNaissance %></p>
        <p><strong>Sexe :</strong> <%= esc(patient.getSexe()) %></p>
        <p><strong>Adresse :</strong> <%= esc(patient.getAdresse()) %></p>
        <p><strong>État civil :</strong> <%= esc(patient.getEtat_civil()) %></p>

        <a href="${pageContext.request.contextPath}/patient/edit?id=<%= patient.getId() %>">
            Modifier
        </a>

    <% } else { %>

        <p>Patient introuvable.</p>

    <% } %>

    <br><br>

    <a href="${pageContext.request.contextPath}/patient/list">
        Retour à la liste
    </a>

</body>
</html>
