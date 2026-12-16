
package main.java.controller;

import main.java.model.Patient;
import main.java.services.PatientService;

import src.main.java.com.framework.annotation.Controller;
import src.main.java.com.framework.annotation.UrlMapping;
import src.main.java.com.framework.annotation.JsonResponse;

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

    // CREATE : afficher le formulaire
    @UrlMapping(value = "/patient/add", method = "GET")
    public ModelAndView add() {

        ModelAndView mv = new ModelAndView();

        mv.setView("/patient/save");

        return mv;
    }

    // CREATE : enregistrer un patient
    @UrlMapping(value = "/patient/save", method = "POST")
    public ModelAndView save(Patient patient) throws Exception {

        service.ajouter(patient);

        ModelAndView mv = new ModelAndView();

        mv.setView("/patient/list");

        return mv;
    }

    // READ : afficher les détails d'un patient
    @UrlMapping(value = "/patient/aff", method = "GET")
    public ModelAndView aff(int id) throws Exception {

        ModelAndView mv = new ModelAndView();

        Patient patient = service.trouver(id);

        mv.addObject("patient", patient);
        mv.setView("/patient/aff");

        return mv;
    }

    // UPDATE : afficher le formulaire de modification
    @UrlMapping(value = "/patient/edit", method = "GET")
    public ModelAndView edit(int id) throws Exception {

        ModelAndView mv = new ModelAndView();

        Patient patient = service.trouver(id);

        mv.addObject("patient", patient);
        mv.setView("/patient/save");

        return mv;
    }

    // UPDATE : modifier un patient
    @UrlMapping(value = "/patient/update", method = "POST")
    public ModelAndView update(Patient patient) throws Exception {

        service.modifier(patient);

        ModelAndView mv = new ModelAndView();

        mv.setView("/patient/list");

        return mv;
    }

    // DELETE : supprimer un patient
    @UrlMapping(value = "/patient/delete", method = "POST")
    public ModelAndView delete(int id) throws Exception {

        service.supprimer(id);

        ModelAndView mv = new ModelAndView();

        mv.setView("/patient/list");

        return mv;
    }

    @JsonResponse
    @UrlMapping(value= "/patients", method = "GET")
    public ModelAndView getAll () throws Exception{
        ModelAndView mv = new ModelAndView();

        List<Patient> patients = service.lister();

        mv.addObject("patients", patients);
        // mv.setView("/patient/list");

        return mv;

    }
}
