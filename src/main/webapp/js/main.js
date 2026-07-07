document.addEventListener("DOMContentLoaded", function() {
    
	// Seleziona elementi del carosello
    let slides = document.querySelectorAll(".carousel-slide");
    let dots = document.querySelectorAll(".dot");
    
    if (slides.length > 0) {
        let currentSlide = 0;
        let slideInterval;

		// Funzione per cambiare slide attiva
        function showSlide(index) {
            slides[currentSlide].classList.remove("active");
            if (dots.length > 0) dots[currentSlide].classList.remove("active");

            currentSlide = index;
			
            slides[currentSlide].classList.add("active");
            if (dots.length > 0) dots[currentSlide].classList.add("active");
        }

		// Passaggio automatico alla slide successiva
        function nextSlide() {
            let next = (currentSlide + 1) % slides.length;
            showSlide(next);
        }

		// Avvio timer carosello
        function startSlideShow() {
            slideInterval = setInterval(nextSlide, 5000);
        }

        startSlideShow();
		
		// Gestione click sui puntini di navigazione
        dots.forEach((dot, index) => {
            dot.addEventListener("click", () => {
                clearInterval(slideInterval);
                
                showSlide(index);
                
                startSlideShow();
            });
        });
    }

});