package com.benjaminalarcon.canciones_y_artistas.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.validation.BindingResult;

import com.benjaminalarcon.canciones_y_artistas.modelos.Artista;
import com.benjaminalarcon.canciones_y_artistas.servicios.ServicioArtistas;

import jakarta.validation.Valid;



@Controller
public class ControladorArtistas {
    @Autowired
    private final ServicioArtistas servicioArtistas;

    public ControladorArtistas(ServicioArtistas servicioArtistas){
        this.servicioArtistas = servicioArtistas;
    }

    @GetMapping("/artistas")
    public String desplegarArtista(Model modelo){
        List<Artista> listaArtistas = servicioArtistas.obtenerTodosLosArtistas();
        modelo.addAttribute("listaArtistas", listaArtistas);
        return "artistas";
    }

    @GetMapping("/artistas/detalle/{id}")
    public String desplegarDetalleArtista(@PathVariable Long id, Model modelo){
        Artista artista = servicioArtistas.obtenerArtistaPorId(id);
        modelo.addAttribute("artista", artista);
        return "detalleArtista";
    }

    @GetMapping("/artistas/formulario/agregar/{id}")
    public String formularioAgregarArtista(@ModelAttribute("Artista") Artista artista, @PathVariable Long id, Model modelo){
        Artista artistaA = servicioArtistas.obtenerArtistaPorId(id);
        modelo.addAttribute("artista", artistaA);
        return "agregarArtista";
    }
    
    @PostMapping("/artistas/procesa/agregar")
    public String procesarAgregarArtista(@Valid @ModelAttribute("Artista") Artista artista, BindingResult validaciones){
        if(validaciones.hasErrors()){
            return "agregarArtista";
        } else {
            this.servicioArtistas.agregarArtista(artista);
            return "redirect:/artistas";
        }
    }

}
