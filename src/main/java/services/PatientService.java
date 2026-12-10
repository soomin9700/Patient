
package main.java.services;

import main.java.model.Patient;
import main.java.repository.PatientRepository;

import java.sql.SQLException;
import java.util.List;

public class PatientService {

    private PatientRepository repository = new PatientRepository();

    // READ : tous les patients
    public List<Patient> lister() throws SQLException {
        return repository.findAll();
    }

    // CREATE
    public void ajouter(Patient p) throws SQLException {

        if (p.getNom() == null || p.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if (p.getSexe() != null && !p.getSexe().equals("M") && !p.getSexe().equals("F")) {
            throw new IllegalArgumentException("Sexe invalide");
        }

        repository.save(p);
    }

    // READ : un patient
    public Patient trouver(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        return repository.findById(id);
    }

    // UPDATE
    public void modifier(Patient p) throws SQLException {

        if (p.getId() <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        if (p.getNom() == null || p.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        Patient existant = repository.findById(p.getId());

        if (existant == null) {
            throw new IllegalArgumentException("Patient introuvable");
        }

        repository.update(p);
    }

    // DELETE
    public void supprimer(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        Patient existant = repository.findById(id);

        if (existant == null) {
            throw new IllegalArgumentException("Patient introuvable");
        }

        repository.delete(id);
    }
}
