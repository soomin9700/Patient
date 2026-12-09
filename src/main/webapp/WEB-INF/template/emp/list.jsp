<%@ page import="main.java.test.model.Employe" %>
<%@ page import="main.java.test.model.Departement" %>
<%@ page import="java.util.List" %>

<%
    List<Employe> employes = (List<Employe>) request.getAttribute("employes");
    List<Departement> departements = (List<Departement>) request.getAttribute("departements");
%>

<h1>Liste des employés</h1>

<% if (employes != null) {
    for (int i=0; i< employes.size(); i++) { %>
        <p>Nom : <%= employes.get(i).getNom() %></p>
        <p>Age : <%= employes.get(i).getAge() %></p>
        <p>DPT: <%= departements.get(i).getDepartement() %></p>
    <% }
   } else { %>
    <p>Aucun employé reçu.</p>
<% } %>