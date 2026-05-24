package com.musicstore.albumes.service;

import com.musicstore.albumes.client.ArtistaClient;
import com.musicstore.albumes.dto.AlbumRequestDTO;
import com.musicstore.albumes.dto.AlbumResponseDTO;
import com.musicstore.albumes.model.Album;
import com.musicstore.albumes.repository.AlbumRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// ═══════════════════════════════════════════════════
// AlbumService.java
// Lógica de negocio para álbumes.
//
// COMUNICACIÓN ENTRE MICROSERVICIOS:
//   Antes de guardar un álbum, validamos que el
//   artista existe llamando a ms-artistas vía
//   ArtistaClient (RestTemplate). Si no existe,
//   se lanza RuntimeException → 400 Bad Request.
// ═══════════════════════════════════════════════════

@Service
@RequiredArgsConstructor
public class AlbumService {

    private final AlbumRepository albumRepository;

    // Cliente HTTP para validar existencia del artista en ms-artistas
    private final ArtistaClient artistaClient;

    // ── MAPEO PRIVADO: Entidad → ResponseDTO ─────────
    private AlbumResponseDTO mapToDTO(Album album) {
        return new AlbumResponseDTO(
                album.getId(),
                album.getTitulo(),
                album.getCodigo(),
                album.getPrecio(),
                album.getAnioLanzamiento(),
                album.getArtistaId(),
                album.getCategoriaId()
        );
    }

    // ── MAPEO PRIVADO: RequestDTO → Entidad ──────────
    private Album mapToEntity(AlbumRequestDTO dto) {
        return new Album(
                null,
                dto.getTitulo(),
                dto.getCodigo(),
                dto.getPrecio(),
                dto.getAnioLanzamiento(),
                dto.getArtistaId(),
                dto.getCategoriaId()
        );
    }

    // ── OBTENER TODOS ────────────────────────────────
    public List<AlbumResponseDTO> obtenerTodos() {
        return albumRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ── OBTENER POR ID ───────────────────────────────
    public Optional<AlbumResponseDTO> obtenerPorId(Long id) {
        return albumRepository.findById(id).map(this::mapToDTO);
    }

    // ── GUARDAR ──────────────────────────────────────
    // Valida que el artista existe antes de guardar
    public AlbumResponseDTO guardar(AlbumRequestDTO dto) {
        // Comunicación inter-microservicio: verifica artista
        if (!artistaClient.existeArtista(dto.getArtistaId())) {
            throw new RuntimeException(
                "El artista con id=" + dto.getArtistaId() + " no existe en ms-artistas"
            );
        }
        return mapToDTO(albumRepository.save(mapToEntity(dto)));
    }

    // ── ACTUALIZAR ───────────────────────────────────
    public Optional<AlbumResponseDTO> actualizar(Long id, AlbumRequestDTO dto) {
        if (!artistaClient.existeArtista(dto.getArtistaId())) {
            throw new RuntimeException(
                "El artista con id=" + dto.getArtistaId() + " no existe en ms-artistas"
            );
        }
        return albumRepository.findById(id).map(existente -> {
            existente.setTitulo(dto.getTitulo());
            existente.setCodigo(dto.getCodigo());
            existente.setPrecio(dto.getPrecio());
            existente.setAnioLanzamiento(dto.getAnioLanzamiento());
            existente.setArtistaId(dto.getArtistaId());
            existente.setCategoriaId(dto.getCategoriaId());
            return mapToDTO(albumRepository.save(existente));
        });
    }

    // ── ELIMINAR ─────────────────────────────────────
    public void eliminar(Long id) {
        albumRepository.deleteById(id);
    }

    // ── BÚSQUEDAS PERSONALIZADAS ─────────────────────

    // Query Method → búsqueda parcial por título
    public List<AlbumResponseDTO> buscarPorTitulo(String texto) {
        return albumRepository.findByTituloContainingIgnoreCase(texto)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // Query Method → filtrar por artista
    public List<AlbumResponseDTO> buscarPorArtista(Long artistaId) {
        return albumRepository.findByArtistaId(artistaId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // @Query JPQL → álbumes bajo presupuesto máximo
    public List<AlbumResponseDTO> buscarBajoPresupuesto(BigDecimal precioMax) {
        return albumRepository.findAlbumesBajoPresupuesto(precioMax)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // SQL nativo → búsqueda por título con LIKE nativo MySQL
    public List<AlbumResponseDTO> buscarPorTituloNativo(String texto) {
        return albumRepository.buscarPorTituloNativo(texto)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

}
