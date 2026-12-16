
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
    boolean modification = patient != null;

    String action = modification ? "update" : "save";

    String dateNaissance = "";
    if (modification && patient.getDateNaissance() != null) {
        dateNaissance = new SimpleDateFormat("yyyy-MM-dd")
                            .format(patient.getDateNaissance());
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier" : "Ajouter" %> un patient</title>
</head>
<body>

    <h1><%= modification ? "Modifier" : "Ajouter" %> un patient</h1>

    <form action="${pageContext.request.contextPath}/patient/<%= action %>"
          method="post">

        <% if (modification) { %>
            <input type="hidden" name="id" value="<%= patient.getId() %>">
        <% } %>

        <div>
            <label>Nom :</label>
            <input type="text"
                   name="nom"
                   value="<%= modification ? esc(patient.getNom()) : "" %>"
                   maxlength="50"
                   required>
        </div>

        <br>

        <div>
            <label>Prénom :</label>
            <input type="text"
                   name="prenom"
                   value="<%= modification ? esc(patient.getPrenom()) : "" %>"
                   maxlength="50">
        </div>

        <br>

        <div>
            <label>Date de naissance :</label>
            <input type="date"
                   name="dateNaissance"
                   value="<%= dateNaissance %>">
        </div>

        <br>

        <div>
            <label>Sexe :</label>
            <select name="sexe">
                <option value="">-- Choisir --</option>
                <option value="M"
                    <%= modification && "M".equals(patient.getSexe()) ? "selected" : "" %>>
                    Masculin
                </option>
                <option value="F"
                    <%= modification && "F".equals(patient.getSexe()) ? "selected" : "" %>>
                    Féminin
                </option>
            </select>
        </div>

        <br>

        <div>
            <label>Adresse :</label>
            <input type="text"
                   name="adresse"
                   value="<%= modification ? esc(patient.getAdresse()) : "" %>"
                   maxlength="50">
        </div>

        <br>

        <div>
            <label>État civil :</label>
            <input type="text"
                   name="etatCivil"
                   value="<%= modification ? esc(patient.getEtat_civil()) : "" %>"
                   maxlength="50">
        </div>

        <br>

        <button type="submit">
            <%= modification ? "Modifier" : "Enregistrer" %>
        </button>

        <a href="${pageContext.request.contextPath}/patient/list">
            Annuler
        </a>

    </form>

</body>
</html>
