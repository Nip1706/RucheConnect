package com.example.RucheCo.security;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException; // Garder l'import si utilisé ailleurs, sinon l'enlever
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class FirebaseAuthenticationProvider implements AuthenticationProvider {

    private final FirebaseAuth firebaseAuth;
    private final UserDetailsService userDetailsService;

    public FirebaseAuthenticationProvider(FirebaseAuth firebaseAuth, UserDetailsService userDetailsService) {
        this.firebaseAuth = firebaseAuth;
        this.userDetailsService = userDetailsService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String email = authentication.getName();
        String password = authentication.getCredentials().toString(); // Le mot de passe (non vérifié ici, voir commentaires précédents)

        try {
            // Cette ligne appelle FirebaseUserDetailsService qui gère déjà les FirebaseAuthException
            UserDetails userDetails = userDetailsService.loadUserByUsername(email);

            // IMPORTANT: Comme discuté, cette implémentation NE VÉRIFIE PAS le mot de passe
            // avec l'Admin SDK. Elle suppose que l'utilisateur est authentifiable si l'email existe.
            // Pour une validation réelle du mot de passe, vous devez recevoir un ID Token du frontend
            // et le vérifier ici, ou utiliser une autre approche sécurisée.

            return new UsernamePasswordAuthenticationToken(userDetails, password, userDetails.getAuthorities());

        } catch (UsernameNotFoundException e) {
            // Attrape les exceptions lancées par FirebaseUserDetailsService quand l'email n'est pas trouvé
            throw new BadCredentialsException("Email ou mot de passe invalide.", e); // Message plus générique pour la sécurité
        }
        // SUPPRIMEZ le bloc catch (FirebaseAuthException e) car il n'est jamais atteint directement ici.
        catch (Exception e) {
            // Catch all other unexpected exceptions
            throw new AuthenticationException("Erreur inattendue lors de l'authentification: " + e.getMessage(), e) {};
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}