package com.musicstore.albumes.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

// ═══════════════════════════════════════════════════
// ArtistaClient.java
// Cliente HTTP para comunicarse con ms-artistas.
//
// PATRÓN DE COMUNICACIÓN ENTRE MICROSERVICIOS:
//   Este microservicio (ms-albumes) necesita validar
//   que un artista existe antes de crear un álbum.
//   En lugar de compartir la BD, llama al endpoint
//   REST de ms-artistas usando RestTemplate.
//
//   Si ms-artistas no está disponible, capturamos
//   la excepción y retornamos false (artista no existe).
// ═══════════════════════════════════════════════════

@Slf4j
@Component
@RequiredArgsConstructor
public class ArtistaClient {

    // RestTemplate es el cliente HTTP de Spring.
    // Lo inyectamos desde RestTemplateConfig.
    private final RestTemplate restTemplate;

    // URL base de ms-artistas
    private static final String ARTISTAS_URL = "http://localhost:8081/api/artistas/";

    // Verifica si un artista existe llamando a ms-artistas.
    // Retorna true si el artista existe (respuesta 200 OK).
    // Retorna false si no existe (404) o si ms-artistas no responde.
    public boolean existeArtista(Long id) {
        try {
            restTemplate.getForObject(ARTISTAS_URL + id, Object.class);
            log.info(">>> ArtistaClient: artista con id={} verificado correctamente.", id);
            return true;
        } catch (RestClientException e) {
            log.warn(">>> ArtistaClient: artista con id={} no encontrado o ms-artistas no disponible. Error: {}",
                    id, e.getMessage());
            return false;
        }
    }

}
