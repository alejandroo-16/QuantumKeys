package com.fpmislata.daw1.quantumkeys.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.fpmislata.daw1.quantumkeys.common.ioc.PlatformIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class GamepageController {
    private final ProductService productService;
    private final PlatformService platformService;

    public GamepageController() {
        this.productService = ProductIoc.createService();
        this.platformService = PlatformIoc.createService();
    }

    @GetMapping("/gamepage/{id}")
    public String gamepage(@PathVariable int id, Model model,HttpSession httpSession) {
        User user = (User) httpSession.getAttribute("user");
        model.addAttribute("user",user);
        Product product = productService.findById(id);
        model.addAttribute("platforms", platformService.findAllPlatforms());
        model.addAttribute("product", product);
        String productFolder = product.getName().replaceAll(" ", "").replaceAll(":", "").replaceAll("'", "");
        List<String> gameplayImages = new ArrayList<>();
        try {
            String folderPath = "static/img/gameplay/" + productFolder + "/";
            Resource[] resources = new PathMatchingResourcePatternResolver()
                    .getResources("classpath:" + folderPath + "*");

            for (Resource resource : resources) {
                if (resource.exists() && resource.isReadable()) {
                    gameplayImages.add("/img/gameplay/" + productFolder + "/" + resource.getFilename());
                }
            }
        } catch (Exception e) {
            System.out.println("Error al acceder a la carpeta: " + e.getMessage());
        }
        model.addAttribute("pictureGameplay", gameplayImages);
        return "gamepage";
    }

}
