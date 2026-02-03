import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Conexao {

    String apiKey = System.getenv("apiKey");

    public Moeda conectaApi(String moeda1, String moeda2, double valor){
        if (apiKey == null || apiKey.isBlank()) {
            throw new RuntimeException(
                    "API Key não encontrada. Configure a variável de ambiente EXCHANGE_API_KEY."
            );
        }
        URI endereco = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + moeda1 + "/" + moeda2 + "/" + valor);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(endereco).build();
        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Não consegui obter a conversão. Tente novamente.");
        }
        Gson gson = new Gson();
        return gson.fromJson(response.body(), Moeda.class);

    }



}
