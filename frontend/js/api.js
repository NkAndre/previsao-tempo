const API_URL =  "http://localhost:8080/clima";

export async function buscarClima(cidade) {
    const resposta = await fetch(
        `${API_URL}?cidade=${encodeURIComponent(cidade)}`
    );

    if (!resposta.ok){
        throw new Error("Erro ao buscar o clima");
    }
    return await resposta.json();
    
}