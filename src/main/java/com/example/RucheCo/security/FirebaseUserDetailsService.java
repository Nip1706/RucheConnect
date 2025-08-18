package com.example.RucheCo.security; // Ou le package que vous avez choisi

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections; // Pour une liste vide d'autorités/rôles

@Service // Indique que c'est un composant Spring
public class FirebaseUserDetailsService implements UserDetailsService {

    private final FirebaseAuth firebaseAuth;

    public FirebaseUserDetailsService(FirebaseAuth firebaseAuth) {
        this.firebaseAuth = firebaseAuth;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try {
            // Tente de récupérer l'utilisateur par son email depuis Firebase Auth
            UserRecord userRecord = firebaseAuth.getUserByEmail(email);

            // Si l'utilisateur est trouvé, construisez un objet UserDetails de Spring Security
            // Pour l'instant, nous n'assignons pas de rôles spécifiques (liste vide de Collections.emptyList())
            // Vous pouvez ajouter des rôles plus tard si nécessaire.
            return new User(userRecord.getEmail(), "", Collections.emptyList());
            // Note: Le mot de passe ici est une chaîne vide car Firebase gère la vérification elle-même.
            // La vraie vérification se fera dans l'AuthenticationProvider.

        } catch (FirebaseAuthException e) {
            // Si l'utilisateur n'est pas trouvé ou s'il y a une erreur Firebase Auth
            throw new UsernameNotFoundException("Utilisateur non trouvé avec l'email: " + email, e);
        }
    }
}