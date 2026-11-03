package it.andrea.gestioneparcoauto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("messaggio", "Benvenuto nel Gestionale Parco Auto");
        return "home"; // → /WEB-INF/templates/home.html
    }
}