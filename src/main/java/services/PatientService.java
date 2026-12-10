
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
}
