package com.example.RucheCo.service;

import com.example.RucheCo.model.Apiculteur;
import com.google.firebase.FirebaseApp; // Pour obtenir l'instance de FirebaseDatabase
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ApiculteurService {

    private static final Logger logger = LoggerFactory.getLogger(ApiculteurService.class);
    private final FirebaseAuth firebaseAuth;
    private final DatabaseReference apiculteursRef; // Référence pour les données des apiculteurs dans RTDB

    @Autowired
    public ApiculteurService(FirebaseApp firebaseApp) { // Injectez FirebaseApp pour obtenir FirebaseAuth et FirebaseDatabase
        this.firebaseAuth = FirebaseAuth.getInstance(firebaseApp);
        FirebaseDatabase database = FirebaseDatabase.getInstance(firebaseApp);
        this.apiculteursRef = database.getReference("apiculteurs"); // Nœud pour stocker les détails des apiculteurs
        logger.info("ApiculteurService initialized with FirebaseAuth and Realtime Database reference.");
    }

    /**
     * Crée un nouvel utilisateur dans Firebase Authentication et stocke ses détails dans la Realtime Database.
     * @param apiculteur L'objet Apiculteur contenant nom, prénom, adresse, email.
     * @param password Le mot de passe de l'utilisateur pour l'authentification Firebase.
     * @return CompletableFuture<Apiculteur> qui contient l'objet Apiculteur créé si l'opération réussit.
     */
    public CompletableFuture<Apiculteur> registerApiculteur(Apiculteur apiculteur, String password) {
        CompletableFuture<Apiculteur> future = new CompletableFuture<>();

        // 1. Créer l'utilisateur dans Firebase Authentication
        UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                .setEmail(apiculteur.getEmail())
                .setEmailVerified(false)
                .setPassword(password)
                .setDisplayName(apiculteur.getPrenom() + " " + apiculteur.getNom()) // Nom affiché dans Firebase Auth
                .setDisabled(false);

        try {
            UserRecord userRecord = firebaseAuth.createUser(request);
            logger.info("Nouvel utilisateur créé dans Firebase Auth avec UID: {}", userRecord.getUid());

            // 2. Stocker les informations détaillées de l'apiculteur dans la Realtime Database
            apiculteur.setId(userRecord.getUid()); // L'ID de l'apiculteur sera l'UID de Firebase Auth
            apiculteursRef.child(apiculteur.getId()).setValue(apiculteur, (error, ref) -> {
                if (error == null) {
                    logger.info("Détails de l'apiculteur sauvegardés dans Realtime Database pour UID: {}", apiculteur.getId());
                    future.complete(apiculteur);
                } else {
                    logger.error("Erreur lors de la sauvegarde des détails de l'apiculteur dans Realtime Database pour UID {}: {}", apiculteur.getId(), error.getMessage());
                    // Optionnel: En cas d'échec de la sauvegarde RTDB, on pourrait supprimer l'utilisateur de Firebase Auth ici
                    // pour éviter des comptes incomplets. Pour cet exemple, on se contente de logger et d'échouer.
                    future.completeExceptionally(new RuntimeException("Échec de la sauvegarde des détails de l'apiculteur dans RTDB", error.toException()));
                }
            });

        } catch (FirebaseAuthException e) {
            logger.error("Erreur lors de la création d'un nouvel utilisateur dans Firebase Auth: {}", e.getMessage());
            future.completeExceptionally(e); // Transférer l'exception de Firebase Auth
        }
        return future;
    }

    /**
     * Récupère un Apiculteur depuis la Realtime Database par son UID.
     * @param uid L'UID de l'apiculteur.
     * @return CompletableFuture<Apiculteur> contenant l'Apiculteur ou null si non trouvé.
     */
    public CompletableFuture<Apiculteur> getApiculteurDetails(String uid) {
        CompletableFuture<Apiculteur> future = new CompletableFuture<>();
        apiculteursRef.child(uid).addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(com.google.firebase.database.DataSnapshot dataSnapshot) {
                Apiculteur apiculteur = dataSnapshot.getValue(Apiculteur.class);
                if (apiculteur != null) {
                    apiculteur.setId(dataSnapshot.getKey()); // Assurez-vous que l'ID est bien l'UID Firebase
                    future.complete(apiculteur);
                } else {
                    logger.warn("Apiculteur non trouvé dans Realtime Database pour UID: {}", uid);
                    future.complete(null);
                }
            }

            @Override
            public void onCancelled(com.google.firebase.database.DatabaseError databaseError) {
                logger.error("Erreur lors de la récupération des détails de l'apiculteur depuis Realtime Database pour UID {}: {}", uid, databaseError.getMessage());
                future.completeExceptionally(databaseError.toException());
            }
        });
        return future;
    }
}