package com.musicstore.albumes.repository;

import com.musicstore.albumes.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

// ═══════════════════════════════════════════════════
// AlbumRepository.java
// Acceso a datos. Tres tipos de consultas demostradas:
//   1. Query Methods (derivadas del nombre del método)
//   2. @Query con JPQL (sobre entidades Java)
//   3. @Query con SQL nativo (directo a MySQL)
// ═══════════════════════════════════════════════════

public interface AlbumRepository extends JpaRepository<Album, Long> {

    // ── TIPO 1: QUERY METHODS ────────────────────────
    // Spring analiza el nombre del método y genera SQL.

    // → SELECT * FROM albumes WHERE UPPER(titulo) LIKE UPPER('%?%')
    List<Album> findByTituloContainingIgnoreCase(String titulo);

    // → SELECT * FROM albumes WHERE precio < ?
    List<Album> findByPrecioLessThan(BigDecimal precio);

    // → SELECT * FROM albumes WHERE anio_lanzamiento = ?
    List<Album> findByAnioLanzamiento(Integer anio);

    // → SELECT * FROM albumes WHERE artista_id = ?
    List<Album> findByArtistaId(Long artistaId);


    // ── TIPO 2: @QUERY CON JPQL ──────────────────────
    // Escrito sobre entidades Java, NO sobre tablas SQL.
    // Hibernate lo traduce al SQL correcto según el dialecto.

    // Álbumes dentro del presupuesto, ordenados por precio DESC
    @Query("SELECT a FROM Album a WHERE a.precio <= :precioMax ORDER BY a.precio DESC")
    List<Album> findAlbumesBajoPresupuesto(@Param("precioMax") BigDecimal precioMax);


    // ── TIPO 3: SQL NATIVO ───────────────────────────
    // nativeQuery=true: Hibernate manda el SQL tal cual a MySQL.
    @Query(
        value = "SELECT * FROM albumes WHERE titulo LIKE CONCAT('%', :texto, '%')",
        nativeQuery = true
    )
    List<Album> buscarPorTituloNativo(@Param("texto") String texto);

}
