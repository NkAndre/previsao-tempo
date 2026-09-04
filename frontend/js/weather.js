import { buscarClima } from "./api.js";

import { formatarData, mostrarErro } from "./util.js";



const input = document.getElementById("search-input");
const botao = document.getElementById("search-btn");

const nomeCidade = document.getElementById("city-name");
const temperatura = document.getElementById("temp-display");
const descricao = document.getElementById("weather-desc");
const umidade = document.getElementById("humidity-display");
const vento = document.getElementById("wind-display");


const iconeClima = document.getElementById("weather-icon-container");
const dataAtual = document.getElementById("current-date");



async function pesquisarClima() {

    const cidade = input.value.trim();

    if (!cidade) {
        return;
    }
    try {
        const dados = await buscarClima(cidade);

        nomeCidade.textContent = dados.name;
        temperatura.textContent = `${Math.round(dados.main.temp)}°C`;
        descricao.textContent = dados.weather[0].description;

        const icone = dados.weather[0].icon;

        iconeClima.innerHTML = `
    <img 
        src="https://openweathermap.org/img/wn/${icone}@2x.png" 
        alt="${dados.weather[0].description}"
    >
`;

        umidade.textContent = `${dados.main.humidity}%`;
        vento.textContent = `${dados.wind.speed} m/s`;

    } catch (erro) {
        console.error(erro);
        descricao.innerHTML = mostrarErro("Cidade não encontrada.");

    }



    dataAtual.textContent = formatarData();
}

botao.addEventListener("click", pesquisarClima);

input.addEventListener("keydown", (evento) => {
    if (evento.key === "Enter") {
        pesquisarClima();
    }
});