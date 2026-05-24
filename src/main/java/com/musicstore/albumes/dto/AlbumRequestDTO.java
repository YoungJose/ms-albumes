package com.musicstore.albumes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// ═══════════════════════════════════════════════════
// AlbumRequestDTO.java
//
// DTO de ENTRADA: lo que el cliente envía en POST/PUT.
// Las validaciones (@NotBlank, @Positive) viven AQUÍ,
// no en la entidad Album.java.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlbumRequestDTO {

    @NotBlank(message = "El título del álbum no puede estar vacío")
    private String titulo;

    @NotBlank(message = "El código del álbum no puede estar vacío")
    private String codigo;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    @NotNull(message = "El año de lanzamiento es obligatorio")
    private Integer anioLanzamiento;

    // Solo el id del artista. El Service valida que existe
    // llamando a ms-artistas via RestTemplate.
    @NotNull(message = "El artistaId es obligatorio")
    private Long artistaId;

    // Id de la categoría (opcional)
    private Long categoriaId;

}
