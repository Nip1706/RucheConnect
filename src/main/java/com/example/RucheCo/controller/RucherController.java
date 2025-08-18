package com.example.RucheCo.controller;

import com.example.RucheCo.model.Rucher;
import com.example.RucheCo.service.RucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication; // Import pour l'authentification
import org.springframework.security.core.context.SecurityContextHolder; // Import pour le contexte de sécurité
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Controller
@RequestMapping("/ruchers")
public class RucherController {

    private final RucherService rucherService;

    @Autowired
    public RucherController(RucherService rucherService) {
        this.rucherService = rucherService;
    }

    // Méthode utilitaire pour obtenir l'ID de l'utilisateur Firebase
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            // Assurez-vous que votre FirebaseUserDetailsService renvoie un Principal qui contient l'UID Firebase
            // Si votre FirebaseUserDetailsService retourne un UserDetails personnalisé avec getUid(),
            // vous devrez le caster. Pour cet exemple, on suppose que getPrincipal() suffit.
            // Si c'est un FirebaseUser (du SDK Firebase Admin), vous pouvez faire :
            // return ((FirebaseUser) authentication.getPrincipal()).getUid();
            
            // Si c'est un objet UserDetails standard de Spring Security, vous devrez peut-être le personnaliser
            // ou obtenir le nom d'utilisateur (email) et ensuite trouver l'UID Firebase.
            // Pour l'instant, on va chercher le nom d'utilisateur (qui est souvent l'email ou l'UID dans Spring Security)
            return authentication.getName(); // Habituellement, getName() retourne le username, qui est souvent l'UID ou l'email.
                                            // Vérifiez ce que votre FirebaseUserDetailsService place comme "username".
                                            // Il est recommandé que ce soit l'UID Firebase pour la facilité.
        }
        throw new IllegalStateException("User not authenticated."); // Ou gérer une redirection vers la page de login
    }


    // MODIFICATION : Appeler getAllRuchersForUser et passer l'ID de l'utilisateur
    @GetMapping
    public String listRuchers(Model model) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId(); // Récupérer l'ID de l'utilisateur connecté
        List<Rucher> ruchers = rucherService.getAllRuchersForUser(userId).get(); // Appeler la méthode filtrée
        model.addAttribute("ruchers", ruchers);
        return "ruchers/list";
    }

    @GetMapping("/new")
    public String newRucherForm(Model model) {
        model.addAttribute("rucher", new Rucher());
        return "ruchers/new";
    }

    // MODIFICATION : Passer l'ID de l'utilisateur à createRucher
    @PostMapping("/save")
    public String saveRucher(@ModelAttribute("rucher") Rucher rucher) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId(); // Récupérer l'ID de l'utilisateur connecté
        rucherService.createRucher(rucher, userId).get(); // Passer l'ID utilisateur au service
        return "redirect:/ruchers";
    }

    // MODIFICATION (SÉCURITÉ) : Vérifier que le rucher appartient à l'utilisateur avant de l'éditer
    @GetMapping("/edit/{id}")
    public String editRucherForm(@PathVariable("id") String id, Model model) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        Rucher rucher = rucherService.getRucher(id).get();
        if (rucher != null && rucher.getUserId().equals(userId)) { // Vérification de la propriété
            model.addAttribute("rucher", rucher);
            return "ruchers/edit";
        } else {
            // Rucher non trouvé ou n'appartient pas à l'utilisateur
            return "error"; // Ou une page "accès refusé"
        }
    }

    // MODIFICATION (SÉCURITÉ) : Vérifier que le rucher appartient à l'utilisateur avant de le mettre à jour
    @PostMapping("/update/{id}")
    public String updateRucher(@PathVariable("id") String id, @ModelAttribute("rucher") Rucher rucher) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        // Optionnel mais recommandé : Récupérer le rucher existant et vérifier son propriétaire
        // avant de permettre la mise à jour. C'est la meilleure pratique de sécurité.
        Rucher existingRucher = rucherService.getRucher(id).get();
        if (existingRucher != null && existingRucher.getUserId().equals(userId)) {
            rucherService.updateRucher(id, rucher).get(); // Assurez-vous que cette méthode ne change pas le userId
            return "redirect:/ruchers";
        } else {
            return "error"; // Accès refusé ou rucher non trouvé
        }
    }
    
    @GetMapping("/api")
@ResponseBody
public List<Rucher> getRuchersForCurrentUser() throws ExecutionException, InterruptedException {
    String userId = getCurrentUserId();
    return rucherService.getAllRuchersForUser(userId).get();
}


    // MODIFICATION (SÉCURITÉ) : Vérifier que le rucher appartient à l'utilisateur avant de le supprimer
    @GetMapping("/delete/{id}")
    public String deleteRucher(@PathVariable("id") String id) throws ExecutionException, InterruptedException {
        String userId = getCurrentUserId();
        // Vérifier que le rucher appartient à l'utilisateur avant de le supprimer
        Rucher existingRucher = rucherService.getRucher(id).get();
        if (existingRucher != null && existingRucher.getUserId().equals(userId)) {
            rucherService.deleteRucher(id).get();
            return "redirect:/ruchers";
        } else {
            return "error"; // Accès refusé ou rucher non trouvé
        }
    }
    
}