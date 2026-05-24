package com.musicstore.albumes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ═══════════════════════════════════════════════════
// AlbumesApplication.java
// Punto de entrada del microservicio ms-albumes.
// Se comunica con ms-artistas vía RestTemplate
// para validar la existencia de artistas.
// ═══════════════════════════════════════════════════

@SpringBootApplication
public class AlbumesApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlbumesApplication.class, args);
    }

}
