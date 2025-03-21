package com.fpmislata.daw1.quantumkeys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class MainController {
    private final ProductService productService;

    @Autowired
    public MainController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("products", productService.findAllProducts());
        return "index";
    }

    @GetMapping("/gamepage/{id}")
    public String gamepage(@PathVariable int id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "gamepage";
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
