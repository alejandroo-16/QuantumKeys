package com.fpmislata.daw1.quantumkeys.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.fpmislata.daw1.quantumkeys.common.ioc.UserIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class RegisterpageController {
    private final UserService userService;

    public RegisterpageController() {
        this.userService = UserIoc.createService();
    }

    @GetMapping("/registerpage")
    public String registerpage() {
        return "registerpage";
    }

    @PostMapping("/registerpage")
    public String registerUser(

            @RequestParam String person_name,
            @RequestParam String first_name,
            @RequestParam String last_name,
            @RequestParam String username,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthdate,
            @RequestParam String country,
            @RequestParam String email,
            @RequestParam String user_password,
            @RequestParam String confirm_password,
            @RequestParam String gender, Model model)

    {
        User user = new User();
        user.setPerson_name(person_name);
        user.setFirst_name(first_name);
        user.setLast_name(last_name);
        user.setUsername(username);
        user.setBirthdate(birthdate);
        user.setCountry(country);
        user.setEmail(email);
        user.setUser_password(user_password);
        user.setConfirm_password(confirm_password);
        user.setGender(gender);

        user.setProfile_picture("user-login-verde.png");

        try {
            userService.createUser(user);
            return "redirect:/loginpage?registered";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("user", user); 
            return "registerpage"; 
        }

    }

    @GetMapping("/loginpage")
    public String loginpage() {
        return "loginpage";
    }

    @PostMapping("/loginpage/verify")
    public String loginUser(@RequestParam String username,
            @RequestParam String user_password,
            HttpSession httpSession, RedirectAttributes redirectAttributes) {

        User user = userService.verifyCredentials(username, user_password);

        if (user != null) {
            httpSession.setAttribute("user", user);
            redirectAttributes.addFlashAttribute("alert", "Se ha iniciado sesión correctamente.");
            return "redirect:/?login=success";
        } else {
            return "redirect:/loginpage?error";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession httpSession) {
        httpSession.invalidate();
        return "redirect:/";
    }

}
