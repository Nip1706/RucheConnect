// src/main/resources/static/firebaseConfig.js
import { initializeApp } from 'https://www.gstatic.com/firebasejs/10.10.0/firebase-app.js';
import { getAuth, createUserWithEmailAndPassword, signInWithEmailAndPassword } from 'https://www.gstatic.com/firebasejs/10.10.0/firebase-auth.js';

const firebaseConfig = {
    apiKey: "AIzaSyCKoPWA6g8wnIgWziWilyO8Hn6B172kCcQ",
    authDomain: "rc-firebase-8a2e2.firebaseapp.com",
    databaseURL: "https://rc-firebase-8a2e2-default-rtdb.europe-west1.firebasedatabase.app",
    projectId: "rc-firebase-8a2e2",
    storageBucket: "rc-firebase-8a2e2.firebasestorage.app",
    messagingSenderId: "518174893986",
    appId: "1:518174893986:web:0d6a8025ccee5ddbfbf4fb"
};

const app = initializeApp(firebaseConfig);
const auth = getAuth(app);

export { auth, createUserWithEmailAndPassword, signInWithEmailAndPassword };