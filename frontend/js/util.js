export function formatarData() {
    const agora = new Date();

    return agora.toLocaleDateString("pt-BR", {
        weekday: "long",
        day: "numeric",
        month: "long",
        year: "numeric"
    });

}

export function mostrarErro(mensagem) {
    return `
        <strong> ${mensagem}</strong>
        <br>
        <span>Verifique o nome e tente novamente.</span>
    `;
}