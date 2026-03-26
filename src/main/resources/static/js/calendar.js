/* ============================================================
   calendar.js - INTEGRAÇÃO FULLCALENDAR + API REST (JAVA)
   Configuração: Semana começando na Segunda-feira (ISO 8601)
   ============================================================ */

document.addEventListener("DOMContentLoaded", function () {
    const calendarEl = document.getElementById("calendar");
    if (!calendarEl) return;

    const calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: "dayGridMonth",
        firstDay: 1, // CONFIGURAÇÃO: 1 define Segunda-feira como o primeiro dia da semana
        headerToolbar: {
            left: "prev,next today",
            center: "title",
            right: "" // Preenchido dinamicamente pela função de saldo
        },

        // --- 1. CARREGAR DADOS DO BANCO (GET) ---
        events: async function(info, successCallback, failureCallback) {
            try {
                const response = await fetch('/api/movements');
                const movements = await response.json();

                const events = movements.map(m => ({
                    id: m.id,
                    title: `${m.description} ${m.category === 'EXPENSE' ? '-' : '+'}${m.amount}€`,
                    start: m.date,
                    className: m.category === 'INCOME' ? 'event-income' : 'event-expense',
                    extendedProps: {
                        description: m.description,
                        amount: m.amount,
                        category: m.category,
                        date: m.date
                    }
                }));

                successCallback(events);
                calculateAndRenderBalance(movements); // Atualiza o saldo no topo
            } catch (error) {
                console.error("Erro ao carregar movimentos:", error);
                failureCallback(error);
            }
        },

        // --- 2. CLICAR EM UM EVENTO (EDIT/DELETE) ---
        eventClick: function(info) {
            const movementData = {
                id: info.event.id,
                description: info.event.extendedProps.description,
                amount: info.event.extendedProps.amount,
                category: info.event.extendedProps.category,
                date: info.event.extendedProps.date
            };

            if (typeof window.openMovementModal === "function") {
                window.openMovementModal(movementData.date, movementData);
            }
        },

        datesSet: function () {
            addDayHoverButtons();
        }
    });

    calendar.render();

    // Vincula a instância para uso global se necessário
    window.fullCalendarInstance = calendar;

    // --- 3. BOTÃO "+" AO PASSAR O MOUSE ---
    function addDayHoverButtons() {
        setTimeout(() => {
            const dayFrames = document.querySelectorAll(".fc-daygrid-day-frame");
            dayFrames.forEach(function (dayFrame) {
                if (dayFrame.querySelector(".day-add-btn")) return;

                const dayCell = dayFrame.closest("[data-date]");
                if (!dayCell) return;

                const selectedDate = dayCell.getAttribute("data-date");
                const addBtn = document.createElement("button");
                addBtn.type = "button";
                addBtn.className = "day-add-btn";
                addBtn.textContent = "+ Add";

                addBtn.addEventListener("click", function (event) {
                    event.preventDefault();
                    event.stopPropagation();
                    if (typeof window.openMovementModal === "function") {
                        window.openMovementModal(selectedDate);
                    }
                });
                dayFrame.appendChild(addBtn);
            });
        }, 100);
    }

    // --- 4. LÓGICA DE SALDO DINÂMICO (INCLUINDO REGRA DO LARANJA) ---
    function calculateAndRenderBalance(movements) {
        let total = 0;
        movements.forEach(m => {
            if (m.category === "INCOME") total += m.amount;
            else total -= m.amount;
        });

        const rightChunk = document.querySelector(".fc-header-toolbar .fc-toolbar-chunk:last-child");
        if (!rightChunk) return;

        // Lógica de cores baseada no valor acumulado
        let balanceClass = "balance-positive"; // Verde

        if (total < 0) {
            balanceClass = "balance-negative"; // Vermelho
        }
        else if (Math.abs(total) < 0.01) {
            balanceClass = "balance-zero"; // Laranja (Conforme solicitado pelo professor)
        }

        rightChunk.innerHTML = `
            <div class="calendar-balance-box">
                <p class="calendar-balance-label">Current balance</p>
                <p class="calendar-balance-value ${balanceClass}">${total.toFixed(2)} €</p>
            </div>
        `;
    }
});