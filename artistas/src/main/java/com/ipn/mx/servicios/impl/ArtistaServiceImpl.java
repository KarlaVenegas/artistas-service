package com.ipn.mx.servicios.impl;

import com.ipn.mx.dominio.entidades.Artista;
import com.ipn.mx.dominio.repositorios.ArtistaRepository;
import com.ipn.mx.servicios.ArtistaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaServiceImpl implements ArtistaService {

    private final ArtistaRepository artistaRepository;

    public ArtistaServiceImpl(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    @Override
    public List<Artista> findAll() { return artistaRepository.findAll(); }

    @Override
    public Optional<Artista> findById(Long id) { return artistaRepository.findById(id); }

    @Override
    public Artista save(Artista artista) { return artistaRepository.save(artista); }

    @Override
    public Artista update(Long id, Artista artista) {
        return artistaRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(artista.getNombre());
                    existing.setNacionalidad(artista.getNacionalidad());
                    existing.setFechaNacimiento(artista.getFechaNacimiento());
                    existing.setGenero(artista.getGenero());
                    return artistaRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Artista no encontrado con id: " + id));
    }

    @Override
    public void deleteById(Long id) { artistaRepository.deleteById(id); }

    @Override
    public List<Artista> searchByName(String nombre) {
        return artistaRepository.findByNombreContainingIgnoreCase(nombre);
    }
}