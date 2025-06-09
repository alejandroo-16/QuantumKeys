package com.fpmislata.daw1.quantumkeys.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

import com.fpmislata.daw1.quantumkeys.common.ioc.PlatformIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.Platform;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MainController {
    private final ProductService productService;
    private final PlatformService platformService;

    public MainController() {
        this.productService = ProductIoc.createService();
        this.platformService = PlatformIoc.createService();
    }

    @GetMapping("/")
    public String index(Model model,HttpSession httpSession) {
        User user = (User) httpSession.getAttribute("user");
        model.addAttribute("user",user);
        List<Product> products = productService.findAllProducts();
        model.addAttribute("allProducts", products);
        model.addAttribute("survivalProducts", productService.findByGenre("open world"));
        List<Platform> platforms = platformService.findAllPlatforms();
        model.addAttribute("platforms", platforms);
        model.addAttribute("mainProduct", productService.findById(13));
        return "index";
    }

    @GetMapping("/cartpage")
    public String cartpage() {
        return "cartpage";
    }

}
