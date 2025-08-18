package com.example.RucheCo.config;

import com.example.RucheCo.security.FirebaseAuthenticationProvider; // Importez votre nouveau provider
import com.example.RucheCo.security.FirebaseUserDetailsService; // Importez votre nouveau service

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Injectez vos services personnalisés
    private final FirebaseUserDetailsService firebaseUserDetailsService;
    private final FirebaseAuthenticationProvider firebaseAuthenticationProvider;

    public SecurityConfig(FirebaseUserDetailsService firebaseUserDetailsService,
                          FirebaseAuthenticationProvider firebaseAuthenticationProvider) {
        this.firebaseUserDetailsService = firebaseUserDetailsService;
        this.firebaseAuthenticationProvider = firebaseAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers(
                    // Anciens chemins (si vous avez des sous-dossiers css/js/images ailleurs)
                    AntPathRequestMatcher.antMatcher("/css/**"),
                    AntPathRequestMatcher.antMatcher("/js/**"),
                    AntPathRequestMatcher.antMatcher("/images/**"),

                    // NOUVEAU : Ajoutez des matchers spécifiques pour les fichiers à la racine de 'static'
                    AntPathRequestMatcher.antMatcher("/login.css"), // <-- AJOUTEZ CETTE LIGNE
                    AntPathRequestMatcher.antMatcher("/login.js"),  // <-- AJOUTEZ CETTE LIGNE
                    AntPathRequestMatcher.antMatcher("/register.js"), // <-- AJOUTEZ CETTE LIGNE
                    AntPathRequestMatcher.antMatcher("/firebaseConfig.js"), // <-- AJOUTEZ CETTE LIGNE

                    // Chemins pour les pages de login/register et la racine
                    AntPathRequestMatcher.antMatcher("/register"),
                    AntPathRequestMatcher.antMatcher("/register/**"), // Au cas où vous auriez des sous-chemins
                    AntPathRequestMatcher.antMatcher("/login"),
                    AntPathRequestMatcher.antMatcher("/login/**"),    // Au cas où vous auriez des sous-chemins
                    AntPathRequestMatcher.antMatcher("/")
                ).permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/dashboard", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .authenticationProvider(firebaseAuthenticationProvider);

            // .csrf(csrf -> csrf.disable()); // Décommentez si vous rencontrez des 403 Forbidden sur les requêtes POST

        return http.build();
    }
}