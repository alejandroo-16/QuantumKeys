package com.fpmislata.daw1.quantumkeys.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class GamepageController {
    private final ProductService productService;

    public GamepageController() {
        this.productService = ProductIoc.createService();
    }

    @GetMapping("/gamepage/{id}")
    public String gamepage(@PathVariable int id, Model model) {
        Product product = productService.findById(id);
        model.addAttribute("product", product);
        return "gamepage";
    }
}
