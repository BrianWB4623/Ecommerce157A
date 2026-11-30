document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll(".account-menu").forEach((menu) => {
        const trigger = menu.querySelector(".account-trigger");

        menu.addEventListener("mouseenter", () => {
            menu.classList.add("open");
            trigger.setAttribute("aria-expanded", "true");
        });

        trigger.addEventListener("click", (event) => {
            event.stopPropagation();
            const isOpen = menu.classList.toggle("open");
            trigger.setAttribute("aria-expanded", String(isOpen));
        });

        document.addEventListener("click", (event) => {
            if (!menu.contains(event.target)) {
                menu.classList.remove("open");
                trigger.setAttribute("aria-expanded", "false");
            }
        });
    });
});
