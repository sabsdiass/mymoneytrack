document.addEventListener("DOMContentLoaded", function () {
    const trigger = document.getElementById("userMenuTrigger");
    const dropdown = document.getElementById("userDropdown");
    const wrapper = document.getElementById("userMenuWrapper");

    if (!trigger || !dropdown || !wrapper) return;

    trigger.addEventListener("click", function (event) {
        event.stopPropagation();
        dropdown.classList.toggle("open");
    });

    document.addEventListener("click", function (event) {
        if (!wrapper.contains(event.target)) {
            dropdown.classList.remove("open");
        }
    });
});