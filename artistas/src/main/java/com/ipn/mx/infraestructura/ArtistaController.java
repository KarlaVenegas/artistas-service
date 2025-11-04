package com.ipn.mx.infraestructura;

import com.ipn.mx.dominio.entidades.Artista;
import com.ipn.mx.servicios.ArtistaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/artists")
@CrossOrigin(origins = "*")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    @GetMapping
    public ResponseEntity<List<Artista>> listar() {
        return ResponseEntity.ok(artistaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artista> obtener(@PathVariable Long id) {
        return artistaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Artista> crear(@Valid @RequestBody Artista artista) {
        Artista creado = artistaService.save(artista);
        return ResponseEntity.created(URI.create("/api/artists/" + creado.getIdArtista())).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artista> actualizar(@PathVariable Long id, @Valid @RequestBody Artista artista) {
        try {
            Artista actualizado = artistaService.update(id, artista);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        artistaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Artista>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(artistaService.searchByName(q));
    }
}