// Este código só serve para validar se os campos estão vazios
// ANTES de mandar para o Java.
document.getElementById("loginForm").addEventListener("submit", function(event) {
    // IMPORTANTE: Não use event.preventDefault() se quiser que o Spring Security funcione!
    // Se você travar o evento, o Java nunca recebe a senha.

    const email = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    if (!email || !password) {
        event.preventDefault(); // Só trava se estiver vazio
        alert("Please fill all fields.");
    }
    // Se estiver tudo ok, ele NÃO dá preventDefault e o formulário segue para o Java
});