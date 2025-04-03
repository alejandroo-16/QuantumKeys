package com.fpmislata.daw1.quantumkeys.controller;
import com.fpmislata.daw1.quantumkeys.common.ioc.UserIoc;
import com.fpmislata.daw1.quantumkeys.domain.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.fpmislata.daw1.quantumkeys.common.ioc.ProductIoc;
import com.fpmislata.daw1.quantumkeys.domain.service.ProductService;

@Controller
public class LoginpageController {
    private final UserService userService;

    public LoginpageController() { this.userService = UserIoc.createService(); }

    @GetMapping("/registerpage")
    public String registerpage() { return "registerpage"; } }
