package com.fpmislata.daw1.quantumkeys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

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
        model.addAttribute("products", productService.obtainAllProducts());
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
