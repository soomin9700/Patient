
package main.java.controller;

import main.java.model.Patient;
import main.java.services.PatientService;

import src.main.java.com.framework.annotation.Controller;
import src.main.java.com.framework.annotation.UrlMapping;
import src.main.java.com.framework.modelandview.ModelAndView;

import java.util.List;

@Controller
public class PatientController {

    private PatientService service = new PatientService();

    // READ : afficher la liste des patients
    @UrlMapping(value = "/patient/list", method = "GET")
    public ModelAndView list() throws Exception {

        ModelAndView mv = new ModelAndView();

        List<Patient> patients = service.lister();

        mv.addObject("patients", patients);
        mv.setView("/patient/list");

        return mv;
    }
}
