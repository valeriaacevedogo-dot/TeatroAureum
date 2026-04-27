const menuBtn = document.getElementById('mobile-menu');
const navLinks = document.querySelector('.nav-links');

menuBtn.addEventListener('click', () => {
    // Esto quita o pone la clase 'active' cada vez que haces clic
    navLinks.classList.toggle('active');
});