
<%@ page import="java.util.List" %>
<%@ page import="main.java.model.Patient" %>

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
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des patients</title>
</head>
<body>

    <h1>Liste des patients</h1>

    <br><br>

    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Sexe</th>
            </tr>
        </thead>

        <tbody>
        <%
            if (patients != null && !patients.isEmpty()) {
                for (Patient p : patients) {
        %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= esc(p.getNom()) %></td>
                <td><%= esc(p.getPrenom()) %></td>
                <td><%= esc(p.getSexe()) %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="4">Aucun patient enregistré.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

</body>
</html>
