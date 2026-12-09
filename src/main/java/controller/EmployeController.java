package main.java.test.controller;

import java.util.ArrayList;
import java.util.List;
import src.main.java.com.framework.annotation.Controller;
import src.main.java.com.framework.annotation.UrlMapping;
import src.main.java.com.framework.annotation.JsonResponse;

import src.main.java.com.framework.file.UploadedFile;
import src.main.java.com.framework.modelandview.ModelAndView;

import main.java.test.model.Employe;
import src.main.java.com.framework.file.UploadedFile;
import src.main.java.com.framework.annotation.Auth;
import src.main.java.com.framework.session.MySession;
import src.main.java.com.framework.annotation.Role;

@Controller
public class EmployeController {

    // @JsonResponse 
    // @UrlMapping(value = "/emp/list", method = "GET")
    // public String listEmp1() {
    //     System.out.println("EmpController.listEmp() exécuté");

    //     return "Stringgg";
    // }

    @UrlMapping(value = "/emp/save", method = "GET")
    public ModelAndView addEmp(List<Employe> employes) {
        System.out.println("EmployeController.addEmp() exécuté");
        ModelAndView mv = new ModelAndView();

        for (Employe employe : employes) {
            System.out.println("Nom: " + employe.getNom());
            System.out.println("Age: " + employe.getAge());

            // mv.addObject("nom", employe.getNom());
            // mv.addObject("age", employe.getAge());
        }
        mv.addObject("employes", employes);
        mv.setView("/emp/list");
        
        return mv;
        
    }


    @UrlMapping(value = "/emp/add", method = "GET")
    public ModelAndView vueSaisieEmp() {
        ModelAndView mv = new ModelAndView();


        mv.setView("/emp/save3");

        return mv;
        
    }

    @UrlMapping(value = "/emp/add1", method = "GET")
    public ModelAndView vueSaisieEmp1() {
        ModelAndView mv = new ModelAndView();


        mv.setView("/emp/save1");

        return mv;
        
    }

    @JsonResponse
    @UrlMapping( value = "/emp/list", method = "GET")
    public ModelAndView listEmp() {

        ModelAndView mv = new ModelAndView();

        mv.addObject(
                "nom",
                "MIantsa"
        );

        mv.addObject(
                "age",
                "18"
        );

        mv.setView(
                "/emp/list"
        );

        return mv;
    }

    @JsonResponse
    @UrlMapping( value = "/emp/string", method = "GET")
    public String StringEmp() {
        return "Stringgg";
    }

    // @UrlMapping(value = "/emp/add", method = "POST")
    // public void Emp() {
    // }

    @UrlMapping(value = "/emp/save", method = "POST")
    public void save(Employe employe) {
        UploadedFile photo = employe.getPhoto();

        System.out.println(employe.getNom());

        if (photo != null) {
            System.out.println(photo.getName());
            System.out.println(photo.getSize());
        }

        // return new ModelAndView();
    }

    @Auth
    @JsonResponse
    @UrlMapping(value = "/emp/list1", method = "GET")
    public ModelAndView listeEmployes() {

        ModelAndView mv = new ModelAndView();

        mv.addObject(
                "nom",
                "Sarindra"
        );

        mv.addObject(
                "age",
                "18"
        );

        mv.setView(
                "/emp/list"
        );

        return mv;
    }

    @UrlMapping(value = "/connect", method = "GET")
    public void connexion(MySession session) {

        session.add("isAuth", true);

    }

    @UrlMapping(value = "/login", method = "GET")
    public ModelAndView afficherLogin() {
        ModelAndView mv = new ModelAndView();
        mv.setView("/login");
        return mv;
    }

    @UrlMapping(value = "/login", method = "POST")
    public ModelAndView login(String login, String password, MySession session) {

        if ("admin".equals(login) && "1234".equals(password)) {

            session.add("isAuth", true);
            List<String> roles = new ArrayList<>();

            roles.add("ADMIN");
            // roles.add("RH");

            session.add("role", roles);

            ModelAndView mv = new ModelAndView();
            mv.setView("employe/liste");
            return mv;
        }

        ModelAndView mv = new ModelAndView();
        mv.setView("login");
        mv.addObject("erreur", "Identifiants incorrects");

        return mv;
    }

    @UrlMapping(value="/logout", method="GET")
    public ModelAndView logout(MySession session) {

        // Supprimer l'indicateur d'authentification
        session.remove("isAuth");
        session.remove("role");

        // Retourner vers la page de connexion
        ModelAndView mv = new ModelAndView();
        mv.setView("/login");

        return mv;
    }

    // @Auth
    @Role({"ADMIN"})
    @UrlMapping(value = "/admin", method = "GET")
    public ModelAndView admin() {

        ModelAndView mv = new ModelAndView();
        mv.setView("/emp/list");

        return mv;
    }



    @Auth
    @Role({"RH", "ADMIN"})
    @UrlMapping(value = "/rh", method = "GET")
    public ModelAndView rh() {

        ModelAndView mv = new ModelAndView();
        mv.setView("/emp/list");

        return mv;
    }
}