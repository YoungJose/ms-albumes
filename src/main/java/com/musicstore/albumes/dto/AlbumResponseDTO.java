package com.musicstore.albumes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// ═══════════════════════════════════════════════════
// AlbumResponseDTO.java
//
// DTO de SALIDA: lo que el servidor devuelve al cliente.
// Sin anotaciones de validación: este DTO es de SALIDA.
// ═══════════════════════════════════════════════════

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlbumResponseDTO {

    private Long id;
    private String titulo;
    private String codigo;
    private BigDecimal precio;
    private Integer anioLanzamiento;
    private Long artistaId;
    private Long categoriaId;

}
