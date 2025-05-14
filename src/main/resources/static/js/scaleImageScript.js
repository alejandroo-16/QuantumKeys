function showImgBigger(img) {
    const divImg = document.getElementById("div-imgBigger");
    const imgBigger = document.getElementById("imgBigger");
    imgBigger.src = img.src;
    divImg.classList.add("active");
}
function closeImgBigger() {
    const divImg = document.getElementById("div-imgBigger");
    divImg.classList.remove("active");
}