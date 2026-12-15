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


     // CREATE
    public void save(Patient p) throws SQLException {

        String sql = """
            INSERT INTO Patient
            (nom, prenom, date_naissance, sexe, adresse, etat_civil)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());

            if (p.getDateNaissance() != null) {
                ps.setDate(3, new java.sql.Date(
                    p.getDateNaissance().getTime()
                ));
            } else {
                ps.setNull(3, Types.DATE);
            }

            ps.setString(4, p.getSexe());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getEtat_civil());

            ps.executeUpdate();
        }
    }

    // READ : récupérer un patient par son ID
    public Patient findById(int id) throws SQLException {

        String sql = "SELECT * FROM Patient WHERE id = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Patient p = new Patient();

                    p.setId(rs.getInt("id"));
                    p.setNom(rs.getString("nom"));
                    p.setPrenom(rs.getString("prenom"));

                    java.sql.Date date = rs.getDate("date_naissance");

                    if (date != null) {
                        p.setDateNaissance(
                            new java.util.Date(date.getTime())
                        );
                    }

                    p.setSexe(rs.getString("sexe"));
                    p.setAdresse(rs.getString("adresse"));
                    p.setEtat_civil(rs.getString("etat_civil"));

                    return p;
                }
            }
        }

        return null;
    }

    // UPDATE
    public void update(Patient p) throws SQLException {

        String sql = """
            UPDATE Patient
            SET nom = ?, prenom = ?, date_naissance = ?,
                sexe = ?, adresse = ?, etat_civil = ?
            WHERE id = ?
        """;

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNom());
            ps.setString(2, p.getPrenom());

            if (p.getDateNaissance() != null) {
                ps.setDate(3, new java.sql.Date(
                    p.getDateNaissance().getTime()
                ));
            } else {
                ps.setNull(3, Types.DATE);
            }

            ps.setString(4, p.getSexe());
            ps.setString(5, p.getAdresse());
            ps.setString(6, p.getEtat_civil());
            ps.setInt(7, p.getId());

            ps.executeUpdate();
        }
    }

    // DELETE
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM Patient WHERE id = ?";

        try (Connection con = Connexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();
        }
    }
}
