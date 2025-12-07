package br.com.alura.modelo;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorDeMoedas {
    public Double converterMoedas(String moedaInicial, String moedaFinal) {


        String url = "https://v6.exchangerate-api.com/v6/405a0ccc2d3500fb9853474e/pair/" + moedaInicial + "/" + moedaFinal;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response;
        try {

            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Gson gson = new Gson();
        var json = gson.fromJson(response.body(), Conversor.class);


        return json.conversion_rate();
    }
}
