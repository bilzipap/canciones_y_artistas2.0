package com.benjaminalarcon.canciones_y_artistas.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.benjaminalarcon.canciones_y_artistas.modelos.Artista;
import com.benjaminalarcon.canciones_y_artistas.repositorios.RepositorioArtistass;

@Service

public class ServicioArtistas {
    
    @Autowired
    private RepositorioArtistass repositorioArtistas;

    public ServicioArtistas(RepositorioArtistass repositorioArtistas){
        this.repositorioArtistas = repositorioArtistas;
    }

    public List<Artista> obtenerTodosLosArtistas(){
        return this.repositorioArtistas.findAll();
    }

    public Artista obtenerArtistaPorId(Long id){
        return this.repositorioArtistas.findById(id).orElse(null);
    }

    public Artista agregarArtista(Artista artista){
        return this.repositorioArtistas.save(artista);
    }
}
