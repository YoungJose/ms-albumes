package com.musicstore.albumes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// ═══════════════════════════════════════════════════
// Album.java
// Entidad JPA. Hibernate la convierte en la tabla
// "albumes" de MySQL automáticamente.
//
// IMPORTANTE - Arquitectura de microservicios:
//   En lugar de una FK real a la tabla de artistas
//   (que estaría en otra base de datos), guardamos
//   solo el artistaId como Long. La validación de
//   que el artista existe se hace via RestTemplate
//   llamando a ms-artistas antes de guardar.
//
// Las validaciones van en AlbumRequestDTO, NO aquí.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "albumes")
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    // Código único del álbum (equivalente al ISBN del libro)
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer anioLanzamiento;

    // Solo el id del artista (sin FK, el artista vive en otro microservicio)
    @Column(nullable = false)
    private Long artistaId;

    // Solo el id de la categoría (sin FK, la categoría vive en otro microservicio)
    @Column
    private Long categoriaId;

}
