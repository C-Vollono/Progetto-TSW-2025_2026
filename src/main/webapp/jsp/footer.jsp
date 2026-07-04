<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.time.Year" %>

</main>

<footer>
    <div class="footer-top">
        <div class="footer-col brand-col">
            <div class="footer-logo">
                <span class="gold-text">Tone</span>Market
            </div>
            <p class="brand-desc">Il tuo punto di riferimento per l'acquisto di strumenti musicali e accessori di alta qualità. Suona la tua passione.</p>
        </div>

        <div class="footer-col links-col">
            <h4>Link Utili</h4>
            <ul>
                <li><a href="${pageContext.request.contextPath}/Home">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/Catalogo">Catalogo Prodotti</a></li>
                <li><a href="${pageContext.request.contextPath}/Profilo">Il Mio Account</a></li>
                <li><a href="${pageContext.request.contextPath}/Carrello">Carrello</a></li>
            </ul>
        </div>

        <div class="footer-col contact-col">
            <h4>Contattaci</h4>
            <ul>
                <li>📍 Via dell'Acustica, 42 - Roma</li>
                <li>📞 +39 06 1234 5678</li>
                <li>✉️ info@tonemarket.it</li>
            </ul>
        </div>
    </div>

    <div class="footer-bottom">
        <p>&copy; <%= Year.now().getValue() %> <span class="gold-text">ToneMarket</span>. Tutti i diritti riservati.</p>
        <p class="team-credit">Sito realizzato dal Gruppo FACTeam - Progetto di gruppo di TSW</p>
    </div>
</footer>

</body>
</html>