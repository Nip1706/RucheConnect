package com.example.RucheCo.service;

import com.example.RucheCo.model.Apiaries;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class ApiariesService {

    private static final Logger logger = LoggerFactory.getLogger(ApiariesService.class);
    private final DatabaseReference apiariesRef;

    @Autowired
    public ApiariesService(FirebaseApp firebaseApp) {
        FirebaseDatabase database = FirebaseDatabase.getInstance(firebaseApp);
        apiariesRef = database.getReference("apiaries");
        logger.info("Realtime Database reference initialized in ApiariesService.");
    }

    public CompletableFuture<String> createApiary(Apiaries apiary, String userId) {
        CompletableFuture<String> future = new CompletableFuture<>();
        String key = apiariesRef.push().getKey();
        apiary.setId(key);
        apiary.setOwnerId(userId);
        apiariesRef.child(key).setValue(apiary, (error, ref) -> {
            if (error == null) {
                logger.info("Apiary created with ID: {} for user: {}", key, userId);
                future.complete(key);
            } else {
                logger.error("Error creating apiary for user {}: {}", userId, error.getMessage());
                future.completeExceptionally(new RuntimeException("Failed to create apiary", error.toException()));
            }
        });
        return future;
    }

    public CompletableFuture<Apiaries> getApiary(String apiaryId) {
        CompletableFuture<Apiaries> future = new CompletableFuture<>();
        apiariesRef.child(apiaryId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                Apiaries apiary = dataSnapshot.getValue(Apiaries.class);
                if (apiary != null) {
                    apiary.setId(dataSnapshot.getKey());
                    logger.info("Apiary found with ID: {}", apiaryId);
                    future.complete(apiary);
                } else {
                    logger.warn("Apiary not found with ID: {}", apiaryId);
                    future.complete(null);
                }
            }
            @Override
            public void onCancelled(DatabaseError databaseError) {
                logger.error("Error getting apiary {}: {}", apiaryId, databaseError.getMessage());
                future.completeExceptionally(new RuntimeException("Failed to get apiary", databaseError.toException()));
            }
        });
        return future;
    }

    public CompletableFuture<List<Apiaries>> getAllApiariesForUser(String userId) {
        CompletableFuture<List<Apiaries>> future = new CompletableFuture<>();
        apiariesRef.orderByChild("ownerId").equalTo(userId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<Apiaries> apiariesList = new ArrayList<>();
                for (DataSnapshot childSnapshot : dataSnapshot.getChildren()) {
                    Apiaries apiary = childSnapshot.getValue(Apiaries.class);
                    if (apiary != null) {
                        apiary.setId(childSnapshot.getKey());
                        apiariesList.add(apiary);
                    }
                }
                logger.info("Retrieved {} apiaries for user {}.", apiariesList.size(), userId);
                future.complete(apiariesList);
            }
            @Override
            public void onCancelled(DatabaseError databaseError) {
                logger.error("Error getting apiaries for user {}: {}", userId, databaseError.getMessage());
                future.completeExceptionally(new RuntimeException("Failed to get apiaries for user", databaseError.toException()));
            }
        });
        return future;
    }

    public CompletableFuture<Void> updateApiary(String apiaryId, Apiaries apiary) {
        CompletableFuture<Void> future = new CompletableFuture<>();
        apiariesRef.child(apiaryId).updateChildren(Map.of(
            "name", apiary.getName(),
            "description", apiary.getDescription(),
            "location", apiary.getLocation(),
            "latitude", apiary.getLatitude(),
            "longitude", apiary.getLongitude()
        ), (error, ref) -> {
            if (error == null) {
                logger.info("Apiary with ID {} updated.", apiaryId);
                future.complete(null);
            } else {
                logger.error("Error updating apiary {}: {}", apiaryId, error.getMessage());
                future.completeExceptionally(new RuntimeException("Failed to update apiary", error.toException()));
            }
        });
        return future;
    }

    public CompletableFuture<Void> deleteApiary(String apiaryId) {
        CompletableFuture<Void> future = new CompletableFuture<>();
        apiariesRef.child(apiaryId).removeValue((error, ref) -> {
            if (error == null) {
                logger.info("Apiary with ID {} deleted.", apiaryId);
                future.complete(null);
            } else {
                logger.error("Error deleting apiary {}: {}", apiaryId, error.getMessage());
                future.completeExceptionally(new RuntimeException("Failed to delete apiary", error.toException()));
            }
        });
        return future;
    }
}