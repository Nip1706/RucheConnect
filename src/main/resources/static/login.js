// src/main/resources/static/login.js
import { auth, signInWithEmailAndPassword } from './firebaseConfig.js';

document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.getElementById('loginForm'); // Récupérer l'élément <form>
    const errorMessage = document.getElementById('errorMessage');

    loginForm.addEventListener('submit', async (e) => { // Écouter l'événement 'submit'
        e.preventDefault();
        const email = loginForm.email.value;
        const password = loginForm.password.value;

        try {
            const userCredential = await signInWithEmailAndPassword(auth, email, password);
            const user = userCredential.user;
            console.log('Connexion réussie:', user);
            window.location.href = '/ruchers';
        } catch (error) {
            console.error('Erreur lors de la connexion:', error.message);
            errorMessage.textContent = getErrorMessage(error.code);
        }
    });

    function getErrorMessage(errorCode) {
        switch (errorCode) {
            case 'auth/invalid-credential':
            case 'auth/wrong-password':
                return 'Email ou mot de passe incorrect.';
            case 'auth/user-not-found':
                return 'Utilisateur non trouvé.';
            default:
                return 'Une erreur s\'est produite lors de la connexion.';
        }
    }
});

