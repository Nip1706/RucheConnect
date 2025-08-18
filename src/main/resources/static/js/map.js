/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


document.addEventListener('DOMContentLoaded', function () {
    const map = L.map('map').setView([48.8566, 2.3522], 6); // Centré sur la France

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '&copy; OpenStreetMap contributors'
    }).addTo(map);

    var rucheIcon = L.icon({
        iconUrl: '/icons/ruches.png',
        iconSize: [38, 38],
        iconAnchor: [19, 38],
        popupAnchor: [0, -38]
    });

    fetch("/ruchers/api")
        .then(response => response.json())
        .then(ruchers => {
            console.log("Ruchers chargés :", ruchers);
            ruchers.forEach(rucher => {
                if (rucher.latitude && rucher.longitude) {
                    const marker = L.marker([rucher.latitude, rucher.longitude], { icon: rucheIcon }).addTo(map);
                    marker.bindPopup(`<strong>${rucher.nom}</strong><br>${rucher.adresse}<br>${rucher.description || ''}<br>Nombre de ruches : ${rucher.ruches ? rucher.ruches.length : 0}`);
                }
            });
        })
        .catch(error => {
            console.error("Erreur lors du chargement des ruchers :", error);
        });
});
