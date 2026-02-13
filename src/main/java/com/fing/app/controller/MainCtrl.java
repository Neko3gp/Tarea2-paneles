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
        List<Integer> listaNumeros = new ArrayList<>();
        // CAMBIO AQUÍ: de i <= 5 a i <= 10
        for (int i = 1; i <= 10; i++) {
            listaNumeros.add(i);
        }

        model.addAttribute("numeros", listaNumeros);
        return "index";
    }
}