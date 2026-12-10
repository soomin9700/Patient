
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
}
