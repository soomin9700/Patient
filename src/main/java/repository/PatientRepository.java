package main.java.repository;

import main.java.model.Patient;
import main.java.util.Connexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientRepository {

    // READ : récupérer tous les patients
    public List<Patient> findAll() throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM Patient";

        try (Connection con = Connexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Patient p = new Patient();

                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrenom(rs.getString("prenom"));

                java.sql.Date date = rs.getDate("date_naissance");

                if (date != null) {
                    p.setDateNaissance(new java.util.Date(date.getTime()));
                }

                p.setSexe(rs.getString("sexe"));
                p.setAdresse(rs.getString("adresse"));
                p.setEtat_civil(rs.getString("etat_civil"));

                patients.add(p);
            }
        }

        return patients;
    }
}
