package com.example.RucheCo.service;

import com.example.RucheCo.model.Hives;
import com.google.firebase.database.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;

@Service
public class RucheService {

    private final DatabaseReference rucheRef;

    public RucheService() {
        this.rucheRef = FirebaseDatabase.getInstance().getReference("hives");
    }

    // Récupérer toutes les ruches pour un rucher donné
    public CompletableFuture<List<Hives>> getRuchesByRucherId(String rucherId) {
        CompletableFuture<List<Hives>> future = new CompletableFuture<>();
        Query query = rucheRef.orderByChild("rucherId").equalTo(rucherId);

        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<Hives> ruches = new ArrayList<>();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Hives ruche = child.getValue(Hives.class);
                    ruches.add(ruche);
                }
                future.complete(ruches);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                future.completeExceptionally(new RuntimeException(error.getMessage()));
            }
        });

        return future;
    }

    // Créer une ruche
    public CompletableFuture<Void> createRuche(Hives ruche) {
        CompletableFuture<Void> future = new CompletableFuture<>();
        String key = rucheRef.push().getKey();
        ruche.setId(key);

        rucheRef.child(key).setValue(ruche, (error, ref) -> {
            if (error != null) {
                future.completeExceptionally(new RuntimeException(error.getMessage()));
            } else {
                future.complete(null);
            }
        });

        return future;
    }

    // Supprimer une ruche
    public CompletableFuture<Void> deleteRuche(String id) {
        CompletableFuture<Void> future = new CompletableFuture<>();

        rucheRef.child(id).removeValue((error, ref) -> {
            if (error != null) {
                future.completeExceptionally(new RuntimeException(error.getMessage()));
            } else {
                future.complete(null);
            }
        });

        return future;
    }

    // Récupérer une ruche par son ID
    public CompletableFuture<Hives> getRuche(String id) {
        CompletableFuture<Hives> future = new CompletableFuture<>();

        rucheRef.child(id).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                Hives ruche = snapshot.getValue(Hives.class);
                future.complete(ruche);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                future.completeExceptionally(new RuntimeException(error.getMessage()));
            }
        });

        return future;
    }

    // Mettre à jour une ruche
    public CompletableFuture<Void> updateRuche(String id, Hives updated) {
        CompletableFuture<Void> future = new CompletableFuture<>();

        updated.setId(id);
        rucheRef.child(id).setValue(updated, (error, ref) -> {
            if (error != null) {
                future.completeExceptionally(new RuntimeException(error.getMessage()));
            } else {
                future.complete(null);
            }
        });

        return future;
    }
}
