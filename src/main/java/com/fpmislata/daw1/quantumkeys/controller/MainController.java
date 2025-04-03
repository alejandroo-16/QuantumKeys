package com.fpmislata.daw1.quantumkeys.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class MainController {
    private final ProductService productService;

    public MainController() {
        this.productService = ProductIoc.createService();
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("allProducts", productService.findAllProducts());
        model.addAttribute("survivalProducts", productService.findByGenre("open world"));
        return "index";
    }

    @GetMapping("/cartpage")
    public String cartpage() {
        return "cartpage";
    }

    @GetMapping("/loginpage")
    public String loginpage() {
        return "loginpage";
    }

    @GetMapping("/registerpage")
    public String registerpage() {
        return "registerpage";
    }
}
