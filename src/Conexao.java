import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Conexao {

    public Moeda conectaApi(String moeda1, String moeda2, double valor){
        URI endereco = URI.create("https://v6.exchangerate-api.com/v6/32e7deee7e4abbc4f2f3cbad/pair/" + moeda1 + "/" + moeda2 + "/" + valor);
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
