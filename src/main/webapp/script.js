document.getElementById("guessButton").addEventListener("click", () => {
  let guess = document.getElementById("guessInput").value;

  fetch("guess", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: "guess=" + guess,
  })
    .then((res) => res.text())
    .then((data) => {
      document.getElementById("feedback").innerHTML = data;
      document.getElementById("guessInput").value = "";
    })
    .catch((err) => console.error(err));
});
