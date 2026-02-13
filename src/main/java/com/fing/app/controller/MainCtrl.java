package com.fing.app.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainCtrl {

    @GetMapping("/tarea")
    public String mostrarTarea(Model model) {
        // 1. Creamos la lista de números del 1 al 5
        List<Integer> listaNumeros = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            listaNumeros.add(i);
        }

        // 2. IMPORTANTE: El nombre "numeros" debe ser igual en el HTML
        model.addAttribute("numeros", listaNumeros);

        return "index";
    }
}