package com.benjaminalarcon.canciones_y_artistas.repositorios;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.benjaminalarcon.canciones_y_artistas.modelos.Artista;

@Repository
public interface RepositorioArtistass extends CrudRepository<Artista, Long> {
    
    List<Artista> findAll();
}
