let lastScrollTop = 0;
const backBtn = document.getElementById("backBtn");

window.addEventListener("scroll", () => {
let currentScroll = window.scrollY || document.documentElement.scrollTop;

if (currentScroll < lastScrollTop) {
    // Cuộn lên → hiện nút
    backBtn.classList.remove("opacity-0", "pointer-events-none");
    backBtn.classList.add("opacity-100");
} else {
    // Cuộn xuống → ẩn nút
    backBtn.classList.add("opacity-0", "pointer-events-none");
    backBtn.classList.remove("opacity-100");
}

lastScrollTop = currentScroll <= 0 ? 0 : currentScroll; // tránh số âm
});