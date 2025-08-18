/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


document.getElementById('load-weather').addEventListener('click', async () => {
    const city = document.getElementById('city').value.trim() || 'Paris';
    try {
        const res = await fetch(`/api/weather?city=${encodeURIComponent(city)}`);
        const data = await res.json();
        if (data.current?.temp_c !== undefined && data.current?.humidity !== undefined) {
            document.getElementById('temp-value').innerText = data.current.temp_c.toFixed(1);
            document.getElementById('humidity-value').innerText = data.current.humidity;
        } else {
            document.getElementById('temp-value').innerText = 'Données non disponibles';
            document.getElementById('humidity-value').innerText = 'Données non disponibles';
        }
    } catch (e) {
        console.error(e);
        document.getElementById('temp-value').innerText = 'Erreur';
        document.getElementById('humidity-value').innerText = 'Erreur';
    }
});
