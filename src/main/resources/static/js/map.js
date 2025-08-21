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

    fetch("/apiaries/api") // endpoint mis à jour
        .then(response => response.json())
        .then(apiaries => {
            console.log("Apiaries chargés :", apiaries);
            apiaries.forEach(apiary => {
                if (apiary.latitude && apiary.longitude) {
                    const marker = L.marker([apiary.latitude, apiary.longitude], { icon: rucheIcon }).addTo(map);
                    marker.bindPopup(`
                        <strong>${apiary.name}</strong><br>
                        ${apiary.location}<br>
                        ${apiary.description || ''}<br>
                        Nombre de ruches : ${apiary.hiveCount || 0}
                    `);
                }
            });
        })
        .catch(error => {
            console.error("Erreur lors du chargement des apiaries :", error);
        });
});
