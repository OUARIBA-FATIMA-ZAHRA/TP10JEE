package com.example.spring_security_auth.web;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        @RequestParam(value = "logout", required = false) String logout,
                        @RequestParam(value = "expired", required = false) String expired,
                        Model model) {

        if (error != null) {
            model.addAttribute("errorMessage", "Identifiants incorrects, veuillez réessayer.");
        }

        if (logout != null) {
            model.addAttribute("logoutMessage", "Vous êtes déconnecté avec succès.");
        }

        if (expired != null) {
            model.addAttribute("errorMessage", "Votre session a expiré. Veuillez vous reconnecter.");
        }

        return "login";
    }

    @GetMapping("/home")
    public String home(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        model.addAttribute("username", username);

        // Ajouter les rôles de l'utilisateur
        Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
        model.addAttribute("roles", authorities);

        return "home";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "admin-dashboard";
    }

    @GetMapping("/manager/dashboard")
    public String managerDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "manager-dashboard";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "user-dashboard";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
