document.addEventListener("DOMContentLoaded", () => {
    let userMenu = document.querySelector(".user-menu");
    let userIcon = document.querySelector(".user-icon");

    if (userIcon && userMenu) {
        userIcon.addEventListener("click", (event) => {
            userMenu.classList.toggle("show");
            event.stopPropagation();
        });

        document.addEventListener("click", (event) => {
            if (!userMenu.contains(event.target) && !userIcon.contains(event.target)) {
                userMenu.classList.remove("show");
            }
        });
    }
});
