package com.fpmislata.daw1.quantumkeys.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fpmislata.daw1.quantumkeys.common.ioc.GenreIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.PlatformIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.GenreService;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class SearchpageController {
    private final ProductService productService;
    private final GenreService genreService;
    private final PlatformService platformService;

    public SearchpageController() {
        this.productService = ProductIoc.createService();
        this.genreService = GenreIoc.createService();
        this.platformService = PlatformIoc.createService();
    }

    @GetMapping("/search/")
    public String search(@RequestParam(required = false) String genreName,
            @RequestParam(required = false) String platformName,
            @RequestParam(required = false) String query, Model model) {
        model.addAttribute("platforms", platformService.findAllPlatforms());
        if (genreName != null) {
            model.addAttribute("products", productService.findByGenre(genreName));
            model.addAttribute("title", genreService.findByGenre(genreName));
        } else if (platformName != null) {
            List<Product> products = productService.findByPlatform(platformName);
            model.addAttribute("products", products);
            model.addAttribute("title", platformService.findByPlatform(platformName));
        } else if (query != null && !query.isEmpty()) {
            List<Product> products = productService.findBySearch(query);
            model.addAttribute("products", products);
        }
        return "searchpage";
    }
}
