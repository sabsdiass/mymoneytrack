document.addEventListener("DOMContentLoaded", function () {

    const notificationList = document.getElementById("notificationList");
    const trigger = document.getElementById("notificationsTrigger");
    const popover = document.getElementById("notificationsPopover");

    if (!notificationList) return;

    // ESTADO INICIAL
    notificationList.innerHTML = "<li class='empty-msg'>Loading notifications...</li>";

    // =========================
    // FUNÇÃO GLOBAL (LOCAL UI)
    // =========================
    window.addNotification = function (message, type = 'info') {

        const emptyMsg = notificationList.querySelector('.empty-msg');
        if (emptyMsg) emptyMsg.remove();

        const li = document.createElement("li");

        const now = new Date();
        const timeStr =
            now.getHours().toString().padStart(2, '0') + ":" +
            now.getMinutes().toString().padStart(2, '0');

        let prefix = "ℹ️ ";

        if (type === 'success') {
            prefix = "✅ ";
            li.style.color = "#4ade80";
        } else if (type === 'error') {
            prefix = "🚫 ";
            li.style.color = "#f87171";
        } else if (type === 'warning') {
            prefix = "⚠️ ";
            li.style.color = "#fbbf24";
        }

        li.innerHTML = `<strong>[${timeStr}]</strong> ${prefix} ${message}`;

        notificationList.prepend(li);

        // limite 6
        if (notificationList.children.length > 6) {
            notificationList.removeChild(notificationList.lastChild);
        }
    };

    // =========================
    // FUNÇÃO: FORMATAR DATA
    // =========================
    function formatTime(dateString) {
        const date = new Date(dateString);

        return date.getHours().toString().padStart(2, '0') + ":" +
               date.getMinutes().toString().padStart(2, '0');
    }

    // =========================
    // FUNÇÃO: RENDER NOTIFICAÇÕES DO BACK
    // =========================
    function renderNotifications(data) {

        notificationList.innerHTML = "";

        if (!data || data.length === 0) {
            notificationList.innerHTML = "<li class='empty-msg'>No notifications yet.</li>";
            return;
        }

        data.slice(0, 6).forEach(notification => {

            const li = document.createElement("li");

            let prefix = "ℹ️ ";
            let color = "#4f4f4f";

            if (notification.type === "success") {
                prefix = "✅ ";
                color = "#4ade80";
            } else if (notification.type === "error") {
                prefix = "🚫 ";
                color = "#f87171";
            } else if (notification.type === "warning") {
                prefix = "⚠️ ";
                color = "#fbbf24";
            }

            li.style.color = color;

            const timeStr = formatTime(notification.createdAt);

            li.innerHTML = `
                <strong>[${timeStr}]</strong>
                ${prefix} ${notification.message}
            `;

            notificationList.appendChild(li);
        });
    }

    // =========================
    // FETCH BACKEND
    // =========================
    function loadNotifications() {

        fetch("/api/notifications")
            .then(response => {
                if (!response.ok) {
                    throw new Error("Erro ao buscar notificações");
                }
                return response.json();
            })
            .then(data => {
                renderNotifications(data);
            })
            .catch(error => {
                console.error("Erro:", error);
                notificationList.innerHTML = "<li class='empty-msg'>Error loading notifications.</li>";
            });
    }

    // =========================
    // INTERFACE (OPEN/CLOSE)
    // =========================
    if (trigger && popover) {

        trigger.addEventListener("click", function (e) {
            e.stopPropagation();
            popover.classList.toggle("open");

            // sempre recarrega quando abrir
            if (popover.classList.contains("open")) {
                loadNotifications();
            }
        });

        document.addEventListener("click", function (e) {
            if (!trigger.contains(e.target)) {
                popover.classList.remove("open");
            }
        });
    }

    // =========================
    // PRIMEIRA CARGA
    // =========================
    loadNotifications();
});