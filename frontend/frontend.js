document.addEventListener("DOMContentLoaded", () => {
  const btn = document.getElementById("btn");
  let clickCount = 0;
  const info = document.createElement("p");
  info.textContent = "Kliknij przycisk, aby sprawdzić działanie frontendu.";
  document.body.appendChild(info);
  btn.addEventListener("click", () => {
    clickCount++;
    info.textContent = `Frontend ZPO działa poprawnie! Liczba kliknięć: ${clickCount}`;
    btn.style.backgroundColor = "#2ecc71";
    btn.textContent = "Działa ✔";
  });
  btn.addEventListener("mouseenter", () => {
    btn.style.opacity = "0.8";
  });
  btn.addEventListener("mouseleave", () => {
    btn.style.opacity = "1";
  });
  console.log("Frontend ZPO załadowany poprawnie");
});