import { auth, createUserWithEmailAndPassword } from './firebaseConfig.js';

document.addEventListener('DOMContentLoaded', () => {
    const registerButton = document.getElementById('registerButton');
    const registerForm = document.getElementById('registerForm');
    const errorMessage = document.getElementById('errorMessage');
    const successMessage = document.getElementById('successMessage'); // Ajout d'un élément pour le message de succès

    registerButton.addEventListener('click', async (e) => {
        e.preventDefault();
        const email = registerForm.email.value;
        const password = registerForm.password.value;

        try {
            const userCredential = await createUserWithEmailAndPassword(auth, email, password);
            const user = userCredential.user;
            console.log('Compte créé:', user);
            errorMessage.textContent = ''; // Effacer les éventuels messages d'erreur
            successMessage.textContent = 'Votre compte a été créé avec succès. Veuillez vous connecter.'; // Afficher le message de succès
            // On ne redirige plus ici: window.location.href = '/ruchers';
        } catch (error) {
            console.error('Erreur lors de la création du compte:', error.message);
            successMessage.textContent = ''; // Effacer les éventuels messages de succès
            errorMessage.textContent = getErrorMessage(error.code);
        }
    });

    function getErrorMessage(errorCode) {
        switch (errorCode) {
            case 'auth/email-already-in-use':
                return 'Cet email est déjà utilisé.';
            case 'auth/invalid-email':
                return 'Adresse email invalide.';
            case 'auth/weak-password':
                return 'Le mot de passe doit contenir au moins 6 caractères.';
            default:
                return 'Une erreur s\'est produite lors de la création du compte.';
        }
    }
});