# 🌤️ Previsão do Tempo

Aplicação web de previsão do tempo desenvolvida para praticar a integração entre **Java, APIs REST e JavaScript**.

O projeto permite pesquisar uma cidade e visualizar informações meteorológicas em tempo real através da API do OpenWeather.

##  Funcionalidades

- 🔎 Pesquisa de cidades
- 🌡️ Temperatura atual
- 💧 Umidade do ar
- 💨 Velocidade do vento
- 🌤️ Ícone correspondente ao clima
- 📅 Exibição da data atual
- 🌎 Suporte a diferentes cidades
- 🔐 Utilização de variável de ambiente para proteger a API Key

## 🛠️ Tecnologias utilizadas

### Backend
<p align="left">
  <a href="https://skillicons.dev">
    <img src="https://skillicons.dev/icons?i=java" />
  </a>
</p>


- Java HttpClient
- HTTP Server
- API REST
- OpenWeather API

### Frontend

<p align="left">
  <a href="https://skillicons.dev">
    <img src="https://skillicons.dev/icons?i=html,css,js" />
  </a>
</p>

- ES6 Modules
- Fetch API
- Font Awesome

---

## ⚙️ Como executar

### 1. Configure a API Key

Crie uma variável de ambiente chamada:

```text
OPENWEATHER_API_KEY
```

com sua chave da API do OpenWeather.

> Nunca coloque sua API Key diretamente no código ou publique sua chave no GitHub.

### 2. Execute o Backend

Abra a pasta `backend` no IntelliJ IDEA e execute:

```text
Main.java
```

O servidor será iniciado em:

```text
http://localhost:8080
```

### 3. Execute o Frontend

Abra o arquivo:

```text
frontend/index.html
```

ou utilize um servidor local, como o **Live Server** do VS Code.

### 4. Pesquise uma cidade

Digite o nome de uma cidade no campo de pesquisa e consulte as informações meteorológicas.

---

## 🎯 Objetivo

Este projeto foi desenvolvido como prática de desenvolvimento **Backend e Full Stack**, trabalhando conceitos como:

- Consumo de APIs externas
- Requisições HTTP
- Criação de rotas
- Variáveis de ambiente
- Integração entre Backend e Frontend
- JavaScript assíncrono
- Organização de código utilizando módulos
- Manipulação do DOM

---

##  Próximas melhorias

- [ ] Tratamento de erros para cidades inexistentes
- [ ] Indicador de carregamento
- [ ] Previsão para os próximos dias
- [ ] Melhorias na responsividade
- [ ] Melhorias na interface
- [ ] Histórico de cidades pesquisadas

---

## 📁 Estrutura do projeto

```text
previsao-tempo/
├── backend/
│   └── src/
│       └── main/
│           └── java/
│               └── clima/
│                   ├── Main.java
│                   ├── ServicoClima.java
│                   └── RotaClima.java
│
├── frontend/
│   ├── css/
│   │   └── style.css
│   ├── js/
│   │   ├── api.js
│   │   ├── util.js
│   │   └── weather.js
│   └── index.html
│
├── .gitignore
└── README.md
```

---

## 👨‍💻 Autor

Desenvolvido por **André** 💻
