package com.fpmislata.daw1.nomprojecte.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    public MainController() {
    }

    @SuppressWarnings("SameReturnValue")
    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @GetMapping("/gamepage")
    public String gamepage() {
        return "gamepage";
    }

    @GetMapping("/cartpage")
    public String cartpage() {
        return "cartpage";
    }
}
