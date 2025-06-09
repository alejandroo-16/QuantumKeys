package com.fpmislata.daw1.quantumkeys.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.fpmislata.daw1.quantumkeys.common.ioc.PlatformIoc;
import com.fpmislata.daw1.quantumkeys.common.ioc.UserIoc;
import com.fpmislata.daw1.quantumkeys.domain.entity.User;
import com.fpmislata.daw1.quantumkeys.domain.service.PlatformService;
import com.fpmislata.daw1.quantumkeys.domain.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProfilepageController {
    private final PlatformService platformService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    @Value("${upload.path}")
    private String uploadDir;

    public ProfilepageController() {
        this.platformService = PlatformIoc.createService();
        this.userService = UserIoc.createService();
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @GetMapping("/profilepage")
    public String profilepage(Model model, HttpSession httpSession) {
        User user = (User) httpSession.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("platforms", platformService.findAllPlatforms());
        return "profilepage";
    }

    @PostMapping("/saveProfileSettings")
    public String saveProfileSettings(
            @RequestParam String username,
            @RequestParam(required = false) MultipartFile profilePicture,
            HttpSession httpSession) {

        User user = (User) httpSession.getAttribute("user");
        if (user == null)
            return "redirect:/login";

        user.setUsername(username);

        if (profilePicture != null && !profilePicture.isEmpty()) {
            try {
                String fileName = profilePicture.getOriginalFilename();
                Path path = Paths.get(uploadDir + fileName);
                Files.write(path, profilePicture.getBytes());

                user.setProfile_picture(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        userService.updateUser(user);
        httpSession.setAttribute("user", user);

        return "redirect:/profilepage";
    }

    @PostMapping("/saveEmailAndPassword")
    public String saveEmailAndPassword(
            @RequestParam String email,
            @RequestParam(required = false) String user_password,
            @RequestParam(required = false) String confirm_password,
            HttpSession httpSession,
            Model model) {

        User user = (User) httpSession.getAttribute("user");
        if (user == null)
            return "redirect:/login";

        user.setEmail(email);

        if (user_password != null && !user_password.isBlank()) {
            if (!user_password.equals(confirm_password)) {
                model.addAttribute("errorMessage", "Las contraseñas no coinciden.");
                return "profilepage";
            }
            user.setUser_password(passwordEncoder.encode(user_password));
        }

        userService.updateUser(user);
        httpSession.setAttribute("user", user);
        return "redirect:/profilepage";
    }

    @PostMapping("/uploadProfilePicture")
    public ResponseEntity<String> uploadProfilePicture(@RequestParam("file") MultipartFile file) {
        try {
            Path path = Paths.get(uploadDir + file.getOriginalFilename());
            Files.write(path, file.getBytes());
            return ResponseEntity.ok("Imagen subida exitosamente");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al subir la imagen");
        }
    }

}
