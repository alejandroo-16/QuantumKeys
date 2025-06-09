let closeButton = document.querySelector(".close-alert");
let alertMessage = document.querySelector(".message-alert");

closeButton.addEventListener("click", () => {
    alertMessage.remove();
});

setTimeout(() => {
    alertMessage.style.display = 'none';
}, 7000)
