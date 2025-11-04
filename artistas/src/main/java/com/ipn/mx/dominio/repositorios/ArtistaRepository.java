package com.ipn.mx.dominio.repositorios;

import com.ipn.mx.dominio.entidades.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    List<Artista> findByNombreContainingIgnoreCase(String nombre);
}