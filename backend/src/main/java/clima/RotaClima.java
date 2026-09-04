package clima;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class RotaClima implements HttpHandler {

    private final ServicoClima servicoClima;

    public RotaClima() {
        servicoClima = new ServicoClima();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String query = exchange.getRequestURI().getQuery();

        String cidade = "São Paulo";

        if (query != null && query.startsWith("cidade=")) {
            cidade = URLDecoder.decode(
                    query.substring(7),
                    StandardCharsets.UTF_8
            );
        }

        String resposta;

        try {
            resposta = servicoClima.buscarClima(cidade);
        } catch (Exception e) {
            e.printStackTrace();
            resposta = "{\"erro\":\"Não foi possível consultar o clima\"}";
        }

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin",
                "*"
        );

        exchange.getResponseHeaders().set(
                "Content-Type",
                "application/json; charset=UTF-8"
        );

        byte[] bytes = resposta.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(200, bytes.length);

        exchange.getResponseBody().write(bytes);

        exchange.getResponseBody().close();
    }
}