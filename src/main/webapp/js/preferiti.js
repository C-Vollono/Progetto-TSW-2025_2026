document.addEventListener("DOMContentLoaded", function () {

    // Crea il div del messaggio una volta sola
    const msgDiv = document.createElement("div");
    msgDiv.id = "msg-preferiti-globale";
    msgDiv.style.cssText = `
        display: none;
        position: fixed;
        bottom: 30px;
        right: 30px;
        padding: 12px 20px;
        border-radius: 8px;
        font-weight: 500;
        z-index: 9999;
        transition: opacity 0.4s;
    `;
    document.body.appendChild(msgDiv);

    function mostraMsg(testo, successo) {
        msgDiv.textContent = testo;
        msgDiv.style.background = successo ? "#d4edda" : "#f8d7da";
        msgDiv.style.color = successo ? "#155724" : "#721c24";
        msgDiv.style.border = successo ? "1px solid #c3e6cb" : "1px solid #f5c6cb";
        msgDiv.style.display = "block";
        msgDiv.style.opacity = "1";

        setTimeout(() => {
            msgDiv.style.opacity = "0";
            setTimeout(() => { msgDiv.style.display = "none"; }, 400);
        }, 3000);
    }

    document.querySelectorAll(".btn-cuore").forEach(function (btn) {
        btn.addEventListener("click", function () {
            const idProdotto = this.getAttribute("data-id");
            const btnClicked = this;

            const params = new URLSearchParams();
            params.append("action", "aggiungiPreferito");
            params.append("idProdotto", idProdotto);

            fetch("Profilo", { method: "POST", body: params })
                .then(response => {
                    if (response.redirected) {
                        window.location.href = response.url;
                        return null;
                    }
                    return response.json();
                })
                .then(data => {
                    if (!data) return;
                    if (data.success) {
                        btnClicked.classList.add("cuore-aggiunto");
                        mostraMsg("✔ " + data.message, true);
                    } else {
                        // Già nei preferiti o altro errore: messaggio inline, NO alert
                        mostraMsg("ℹ " + (data.message || "Prodotto già nei preferiti."), false);
                    }
                })
                .catch(() => mostraMsg("✘ Errore di connessione.", false));
        });
    });
});