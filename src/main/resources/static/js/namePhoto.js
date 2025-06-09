document.getElementById("uploadImg").addEventListener("change", function () {
    let fileName = this.files.length > 0 ? this.files[0].name : "Ningún archivo seleccionado";
    document.getElementById("file-name").textContent = fileName;
});
