package clima;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ServicoClima {

    private final HttpClient cliente;

    public ServicoClima() {
        cliente = HttpClient.newHttpClient();
    }

    public String buscarClima(String cidade) throws Exception {

        String apiKey = System.getenv("OPENWEATHER_API_KEY");

        String cidadeCodificada = URLEncoder.encode(
                cidade,
                StandardCharsets.UTF_8
        );

        String url = "https://api.openweathermap.org/data/2.5/weather"
                + "?q=" + cidadeCodificada
                + "&appid=" + apiKey
                + "&units=metric"
                + "&lang=pt_br";

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resposta = cliente.send(
                requisicao,
                HttpResponse.BodyHandlers.ofString()
        );

        return resposta.body();
    }
}