package com.musicstore.albumes.controller;

import com.musicstore.albumes.dto.AlbumRequestDTO;
import com.musicstore.albumes.dto.AlbumResponseDTO;
import com.musicstore.albumes.service.AlbumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

// ═══════════════════════════════════════════════════
// AlbumController.java
// Capa web: recibe HTTP, delega al Service, responde JSON.
// CRUD completo + cuatro endpoints de búsqueda.
// ═══════════════════════════════════════════════════

@RestController
@RequestMapping("/api/albumes")
@RequiredArgsConstructor
public class AlbumController {

    private final AlbumService albumService;

    // ── GET /api/albumes ─────────────────────────────
    @GetMapping
    public ResponseEntity<List<AlbumResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(albumService.obtenerTodos());
    }

    // ── GET /api/albumes/{id} ────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> obtenerPorId(@PathVariable Long id) {
        return albumService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ── POST /api/albumes ────────────────────────────
    // 201 Created. Valida el artista via ms-artistas.
    @PostMapping
    public ResponseEntity<AlbumResponseDTO> crear(@Valid @RequestBody AlbumRequestDTO dto) {
        return ResponseEntity.status(201).body(albumService.guardar(dto));
    }

    // ── PUT /api/albumes/{id} ────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AlbumRequestDTO dto) {
        return albumService.actualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ── DELETE /api/albumes/{id} ─────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (albumService.obtenerPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        albumService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ── ENDPOINTS DE BÚSQUEDA ────────────────────────

    // GET /api/albumes/buscar?titulo=thriller  → Query Method
    @GetMapping("/buscar")
    public ResponseEntity<List<AlbumResponseDTO>> buscarPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(albumService.buscarPorTitulo(titulo));
    }

    // GET /api/albumes/artista/1  → Query Method por artistaId
    @GetMapping("/artista/{id}")
    public ResponseEntity<List<AlbumResponseDTO>> buscarPorArtista(@PathVariable Long id) {
        return ResponseEntity.ok(albumService.buscarPorArtista(id));
    }

    // GET /api/albumes/presupuesto?max=30.0  → @Query JPQL ordenado
    @GetMapping("/presupuesto")
    public ResponseEntity<List<AlbumResponseDTO>> bajoPresupuesto(@RequestParam BigDecimal max) {
        return ResponseEntity.ok(albumService.buscarBajoPresupuesto(max));
    }

    // GET /api/albumes/buscar-nativo?texto=rock  → SQL nativo
    @GetMapping("/buscar-nativo")
    public ResponseEntity<List<AlbumResponseDTO>> buscarNativo(@RequestParam String texto) {
        return ResponseEntity.ok(albumService.buscarPorTituloNativo(texto));
    }

}
