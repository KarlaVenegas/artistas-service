package com.ipn.mx.servicios;

import com.ipn.mx.dominio.entidades.Artista;
import java.util.List;
import java.util.Optional;

public interface ArtistaService {
    List<Artista> findAll();
    Optional<Artista> findById(Long id);
    Artista save(Artista artista);
    Artista update(Long id, Artista artista);
    void deleteById(Long id);
    List<Artista> searchByName(String nombre);
}