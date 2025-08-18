package com.example.RucheCo.controller;

import com.example.RucheCo.model.Apiculteur;
import com.example.RucheCo.service.ApiculteurService;
import com.google.firebase.ErrorCode;
import com.google.firebase.auth.FirebaseAuthException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.concurrent.ExecutionException;

@Controller
public class AuthController {

    private final ApiculteurService apiculteurService;

    @Autowired
    public AuthController(ApiculteurService apiculteurService) {
        this.apiculteurService = apiculteurService;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("apiculteur", new Apiculteur());
        return "register";
    }

    @PostMapping("/register")
    public String registerApiculteur(@ModelAttribute("apiculteur") Apiculteur apiculteur,
                                    @RequestParam String password,
                                    RedirectAttributes redirectAttributes) {
        try {
            apiculteurService.registerApiculteur(apiculteur, password).get();
            redirectAttributes.addFlashAttribute("message", "Inscription réussie ! Vous pouvez maintenant vous connecter.");
            return "redirect:/login";
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            String errorMessage = "Erreur lors de l'inscription.";
            if (cause instanceof FirebaseAuthException) {
                FirebaseAuthException fae = (FirebaseAuthException) cause;
                ErrorCode errorCode = fae.getErrorCode(); // Récupérer le code d'erreur

                // Remplacement du switch par une série de if-else if
                if ("email-already-exists".equals(errorCode)) {
                    errorMessage = "Cet email est déjà utilisé.";
                } else if ("invalid-email".equals(errorCode)) {
                    errorMessage = "L'adresse email est invalide.";
                } else if ("weak-password".equals(errorCode)) {
                    errorMessage = "Le mot de passe est trop faible (doit contenir au moins 6 caractères).";
                } else {
                    errorMessage += " " + fae.getMessage();
                }
            } else {
                errorMessage += " Une erreur inattendue est survenue: " + cause.getMessage();
            }
            redirectAttributes.addFlashAttribute("error", errorMessage);
            return "redirect:/register";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            redirectAttributes.addFlashAttribute("error", "L'opération d'inscription a été interrompue.");
            return "redirect:/register";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }
}