package com.musicstore.albumes.config;

import com.musicstore.albumes.model.Album;
import com.musicstore.albumes.repository.AlbumRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// ═══════════════════════════════════════════════════
// DataInitializer.java
// Inserta álbumes de prueba al arrancar la aplicación.
//
// NOTA: Los artistaId (1,2,3,4,5) corresponden a los
// artistas insertados por ms-artistas. En producción
// estos ids vendrían del cliente que crea el álbum.
// ═══════════════════════════════════════════════════

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AlbumRepository albumRepository;

    @Override
    public void run(String... args) {

        // ── GUARDIA PRINCIPAL ────────────────────────
        if (albumRepository.count() > 0) {
            log.info(">>> DataInitializer: la BD ya tiene datos, se omite la carga inicial.");
            return;
        }

        log.info(">>> DataInitializer: BD vacía detectada, insertando álbumes de prueba...");

        // ── ÁLBUMES ───────────────────────────────────
        // artistaId referencia a artistas en ms-artistas (sin FK real).
        // categoriaId referencia a categorías en ms-categorias.
        albumRepository.save(new Album(null, "Thriller", "ALB-001",
                new BigDecimal("29.99"), 1982, 1L, 1L));
        albumRepository.save(new Album(null, "Bad", "ALB-002",
                new BigDecimal("24.99"), 1987, 1L, 1L));
        albumRepository.save(new Album(null, "A Night at the Opera", "ALB-003",
                new BigDecimal("34.99"), 1975, 2L, 2L));
        albumRepository.save(new Album(null, "News of the World", "ALB-004",
                new BigDecimal("31.50"), 1977, 2L, 2L));
        albumRepository.save(new Album(null, "Sinfonía N.º 9", "ALB-005",
                new BigDecimal("19.99"), 1824, 3L, 3L));

        log.info(">>> DataInitializer: {} álbumes insertados correctamente.",
                albumRepository.count());
    }
}
