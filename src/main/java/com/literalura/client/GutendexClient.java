package com.literalura.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.literalura.dto.RespuestaApiDto;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Cliente HTTP que consume la API pública de Gutendex.
 * Usa HttpClient nativo de Java 11+ — sin dependencias adicionales para HTTP.
 */
@Component
public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books";

    private final HttpClient httpClient;
    private final Gson gson;

    public GutendexClient() {
        this.httpClient = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.ALWAYS)  // sigue redirecciones 301/302
                .build();
        this.gson = new GsonBuilder().create();
    }

    public RespuestaApiDto buscarPorTitulo(String titulo) {
        String tituloEncoded = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
        String url = BASE_URL + "?search=" + tituloEncoded;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(
                    request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body(), RespuestaApiDto.class);
        } catch (IOException | InterruptedException e) {
            System.out.println("\n⚠️  Error al conectar con la API: " + e.getMessage());
            return null;
        }
    }
}