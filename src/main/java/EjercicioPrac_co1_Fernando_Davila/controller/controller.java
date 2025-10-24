package com.tuempresa.biblioteca.controllers;

import EjercicioPrac_co1_Fernando_Davila.service;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controller {
    private final controller2 controller2;
    public controller(controller2 controller2) { this.controller2 = controller2; }

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("title", "Inicio");
        model.addAttribute("books", controller2.findAll());
        model.addAttribute("newBook", new EjercicioPrac_co1_Fernando_Davila.domain());
        return "index";
    }
}
