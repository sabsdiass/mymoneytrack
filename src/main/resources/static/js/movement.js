/* ============================================================
   movement.js - LÓGICA DE NEGÓCIO, SEGURANÇA E AUDITORIA
   ============================================================ */

window.myMoneyTrackCalendar = null;

// Variável global para garantir que o modal saiba a role atual
let userRoleGlobal = "";

function loadUserSession() {
    // Esta função agora busca os dados do seu novo UserController em infrastructure
    fetch('/api/user/me')
        .then(response => response.json())
        .then(data => {
            userRoleGlobal = data.role.toUpperCase();
            document.getElementById("display-user-name").textContent = data.name;
            document.getElementById("display-user-role").textContent = data.role;
        })
        .catch(err => console.error("Erro ao carregar sessão:", err));
}

// --- 2. CONTROLE DO MODAL ---
window.openMovementModal = function (selectedDate, eventData = null) {
    const modalOverlay = document.getElementById("movementModalOverlay");
    const modalTitle = document.getElementById("modalTitle");
    const deleteBtn = document.getElementById("deleteMovementBtn");

    const idInput = document.getElementById("movementId");
    const descInput = document.getElementById("movementDescription");
    const amountInput = document.getElementById("movementAmount");
    const catInput = document.getElementById("movementCategory");
    const dateInput = document.getElementById("movementDate");

    if (!modalOverlay) return;

    if (eventData) {
        modalTitle.textContent = "Edit Movement";
        idInput.value = eventData.id;
        descInput.value = eventData.description;
        amountInput.value = eventData.amount;
        catInput.value = eventData.category;
        dateInput.value = eventData.date;
        deleteBtn.style.display = "block";

        // Lógica de Permissão Corrigida para incluir SUPERADMIN
        const role = userRoleGlobal || document.getElementById("display-user-role").textContent.trim().toUpperCase();

        if (role === "ADMIN" || role === "SUPERADMIN" || role === "SUPER") {
            deleteBtn.classList.remove("role-denied");
            deleteBtn.classList.add("role-allowed");
            deleteBtn.disabled = false;
            deleteBtn.style.pointerEvents = "auto";
        } else {
            deleteBtn.classList.remove("role-allowed");
            deleteBtn.classList.add("role-denied");
            deleteBtn.disabled = true;
            deleteBtn.style.pointerEvents = "none";
        }
    } else {
        modalTitle.textContent = "Add income or expense";
        document.getElementById("movementForm").reset();
        idInput.value = "";
        dateInput.value = selectedDate;
        deleteBtn.style.display = "none";
    }

    modalOverlay.classList.add("open");
};

window.closeMovementModal = function () {
    const modalOverlay = document.getElementById("movementModalOverlay");
    if (modalOverlay) modalOverlay.classList.remove("open");
};

async function deleteMovement() {
    const id = document.getElementById("movementId").value;
    const description = document.getElementById("movementDescription").value;
    if (!id) return;

    if (confirm("Are you sure you want to delete this?")) {
        try {
            const response = await fetch(`/api/movements/${id}`, {
                method: 'DELETE'
            });

            if (response.status === 403) {
                alert("You don't have permission to delete this!");
                return;
            }

            if (response.ok) {
                const currentRole = document.getElementById("display-user-role").textContent;
                if (window.notifyAdminAction) {
                    window.notifyAdminAction(currentRole, "DELETED", description || "Movement ID " + id);
                }
                window.closeMovementModal();
                setTimeout(() => location.reload(), 500);
            }
        } catch (error) {
            console.error("Error:", error);
        }
    }
}

document.addEventListener("DOMContentLoaded", function () {
    loadUserSession();
    const movementForm = document.getElementById("movementForm");
    const deleteBtn = document.getElementById("deleteMovementBtn");

    ["closeMovementModalBtn", "cancelMovementBtn"].forEach(id => {
        const btn = document.getElementById(id);
        if (btn) btn.addEventListener("click", window.closeMovementModal);
    });

    if (deleteBtn) deleteBtn.addEventListener("click", deleteMovement);

    if (movementForm) {
        movementForm.addEventListener("submit", function (event) {
            event.preventDefault();
            const id = document.getElementById("movementId").value;
            const movementData = {
                description: document.getElementById("movementDescription").value,
                amount: parseFloat(document.getElementById("movementAmount").value),
                category: document.getElementById("movementCategory").value,
                date: document.getElementById("movementDate").value
            };

            const method = id ? 'PUT' : 'POST';
            const url = id ? `/api/movements/${id}` : '/api/movements';

            fetch(url, {
                method: method,
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(movementData)
            })
            .then(response => {
                if (!response.ok) throw new Error("Error saving.");
                return response.json();
            })
            .then(() => {
                window.closeMovementModal();
                location.reload();
            })
            .catch(error => alert(error.message));
        });
    }
});