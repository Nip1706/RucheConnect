/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


function loadLightTheme() {
    const link = document.createElement('link');
    link.rel = 'stylesheet';
    link.href = '/theme.css';
    link.id = 'light-theme-stylesheet';
    document.head.appendChild(link);
}

const isLightMode = localStorage.getItem('theme') === 'light';
if (isLightMode) {
    document.body.classList.add('light-mode');
    loadLightTheme();
}
