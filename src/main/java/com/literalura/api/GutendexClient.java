package com.literalura.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.dto.GutendexResponseDTO;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Component
public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GutendexClient() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public GutendexResponseDTO searchBooksByTitle(String title) {
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + encodedTitle))
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IllegalStateException("Error en la API Gutendex. Codigo HTTP: " + response.statusCode());
            }
            return objectMapper.readValue(response.body(), GutendexResponseDTO.class);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo parsear la respuesta JSON de Gutendex.", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Solicitud HTTP interrumpida.", e);
        }
    }
}
