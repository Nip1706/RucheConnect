package com.example.RucheCo.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth; // Import FirebaseAuth
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;

@Configuration
public class FirebaseConfig {

    private static final Logger logger = LoggerFactory.getLogger(FirebaseConfig.class);

    @Autowired
    private ResourceLoader resourceLoader;

    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        logger.info("Attempting to initialize Firebase App for Realtime Database...");
        InputStream serviceAccount = resourceLoader.getResource("classpath:firebase-credentials.json").getInputStream();

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                // No projectId needed explicitly for Realtime Database in basic setup
                .setDatabaseUrl("https://rc-firebase-8a2e2-default-rtdb.europe-west1.firebasedatabase.app") // Remplace par ton URL de la Realtime Database
                .build();

        FirebaseApp app = FirebaseApp.initializeApp(options);
        logger.info("Firebase App initialized successfully for Realtime Database: {}", app.getName());
        return app;
    }

    @Bean
    public FirebaseAuth firebaseAuth() throws IOException {
        // Récupère l'instance de FirebaseApp que nous venons de configurer
        FirebaseApp app = firebaseApp();
        return FirebaseAuth.getInstance(app);
    }
}