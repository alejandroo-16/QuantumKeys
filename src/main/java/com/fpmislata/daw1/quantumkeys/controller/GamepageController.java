package com.fpmislata.daw1.quantumkeys.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fpmislata.daw1.quantumkeys.common.ioc.PlatformIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class GamepageController {
    private final ProductService productService;
    private final PlatformService platformService;

    public GamepageController() {
        this.productService = ProductIoc.createService();
        this.platformService = PlatformIoc.createService();
    }

    @GetMapping("/gamepage/{id}")
    public String gamepage(@PathVariable int id, Model model) {
        Product product = productService.findById(id);
        model.addAttribute("platforms", platformService.findAllPlatforms());
        model.addAttribute("product", product);
        String productFolder = product.getName().replaceAll(" ", "").replaceAll(":", "").replaceAll("'", "");
        List<String> gameplayImages = new ArrayList<>();
        try {
            ClassPathResource resource = new ClassPathResource("static/img/gameplay/" + productFolder);
            File folder = resource.getFile();
            if (folder.exists() && folder.isDirectory()) {
                for (File file : folder.listFiles()) {
                    if (file.isFile()) {
                        gameplayImages.add("/img/gameplay/" + productFolder + "/" + file.getName());
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error al acceder a la carpeta: " + e.getMessage());
        }
        model.addAttribute("pictureGameplay", gameplayImages);
        return "gamepage";
    }

}
