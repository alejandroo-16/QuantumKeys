document.addEventListener('DOMContentLoaded', function () {
    const links = document.querySelectorAll('.sidebar ul li a');
    const profileTitle = document.querySelector('.main-content .main-default h1');
    const profileText = document.querySelector('.main-content .main-default p');
    const profileSection = document.getElementById('profileSection');
    const emailSection = document.getElementById('emailPasswordSection');
    const languageSection = document.getElementById('languageSection');
    const billingSection = document.getElementById('billingAddressSection'); // Nueva sección de facturación

    links.forEach(link => {
        link.addEventListener('click', function (event) {
            event.preventDefault();
            const sectionId = this.getAttribute('href').substring(1);

            // Siempre ocultamos el título y el texto inicial
            profileTitle.style.display = 'none';
            profileText.style.display = 'none';

            // Ocultamos todas las secciones por defecto
            profileSection.style.display = 'none';
            emailSection.style.display = 'none';
            languageSection.style.display = 'none';
            billingSection.style.display = 'none'; // Ocultamos la sección de dirección de facturación

            // Mostramos la sección correspondiente según la opción clicada
            if (sectionId === 'profileCustom') {
                profileSection.style.display = 'block';
            } else if (sectionId === 'emailPassword') {
                emailSection.style.display = 'block';
            } else if (sectionId === 'language') {
                languageSection.style.display = 'block';
            } else if (sectionId === 'billingAddress') {
                billingSection.style.display = 'block'; // Mostramos la sección de facturación
            }

            // Cambiar la URL sin recargar la página
            history.pushState(null, '', `#${sectionId}`);
        });
    });
});
