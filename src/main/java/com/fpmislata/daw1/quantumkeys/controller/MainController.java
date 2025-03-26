package com.fpmislata.daw1.quantumkeys.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.fpmislata.daw1.quantumkeys.domain.entity.Genre;
import com.fpmislata.daw1.quantumkeys.domain.service.GenreService;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.GenreServiceImpl;
import com.fpmislata.daw1.quantumkeys.domain.service.impl.ProductServiceImpl;

@Controller
public class MainController {
    private final ProductService productService;
    private final GenreService genreService;

    public MainController() {
        this.productService = new ProductServiceImpl();
        this.genreService = new GenreServiceImpl();
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("products", productService.findByGenre(genreService.findById(10)));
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
