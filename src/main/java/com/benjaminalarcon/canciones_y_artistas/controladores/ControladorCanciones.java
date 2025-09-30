package com.benjaminalarcon.canciones_y_artistas.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.benjaminalarcon.canciones_y_artistas.modelos.Artista;
import com.benjaminalarcon.canciones_y_artistas.modelos.Canciones;
import com.benjaminalarcon.canciones_y_artistas.repositorios.RepositorioCanciones;
import com.benjaminalarcon.canciones_y_artistas.servicios.ServicioArtistas;
import com.benjaminalarcon.canciones_y_artistas.servicios.ServicioCanciones;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;






@Controller
public class ControladorCanciones {
    
    @Autowired
    private final ServicioCanciones servicioCanciones;

    @Autowired
    private final ServicioArtistas servicioArtistas;

    public ControladorCanciones (ServicioCanciones servicioCanciones, RepositorioCanciones repositorioCanciones, com.benjaminalarcon.canciones_y_artistas.servicios.ServicioArtistas servicioArtistas){
        this.servicioCanciones = servicioCanciones;
        this.servicioArtistas = servicioArtistas;
    }

    @GetMapping("/canciones")
    public String desplegarCanciones(Model modelo){
        List<Canciones> listaCanciones = this.servicioCanciones.obtenerCanciones();
        modelo.addAttribute("listaCanciones", listaCanciones);
        return "canciones";
    }

    @GetMapping("/canciones/detalle/{id}")
    public String desplegarDetalleCancion(@PathVariable Long id, Model modelo) {
        Canciones cancionA = servicioCanciones.obtenerCancionesporId(id);
        modelo.addAttribute("cancion", cancionA);
        return "detalleCancion";
    }
    
    @GetMapping("/canciones/formulario/agregar/{id}")
    public String formularioAgregarCancion(@ModelAttribute("Cancion") Canciones Cancion, @PathVariable Long id, Model modelo){
        Canciones cancionA = servicioCanciones.obtenerCancionesporId(id);
        modelo.addAttribute("cancion", cancionA);
        modelo.addAttribute("listaArtistas", servicioArtistas.obtenerTodosLosArtistas());
        return "agregarCancion";
    }

    @GetMapping("/canciones/formulario/editar/{id}")
    public String actualizarCancion(@PathVariable Long id, Model modelo) {
        Canciones cancion = this.servicioCanciones.obtenerCancionesporId(id);
        modelo.addAttribute("Cancion", cancion);
        return "editarCancion";
    }

    
    @PostMapping("/canciones/procesa/agregar")
    public String agregarCancion(@Valid @ModelAttribute("Cancion") Canciones Cancion, BindingResult validaciones, @RequestParam Long id_artista, Model modelo){
        if(validaciones.hasErrors()){
            modelo.addAttribute("listaArtistas", servicioArtistas.obtenerTodosLosArtistas());
            return "agregarCancion";
        }
        
        Artista artista = servicioArtistas.obtenerArtistaPorId(id_artista);
        Cancion.setArtista(artista);
        this.servicioCanciones.agregarCancion(Cancion);
        return "redirect:/canciones";
    }

    
    @PutMapping("/canciones/procesa/editar/{id}")
    public String procesarEditarCancion(@Valid @ModelAttribute("Cancion") Canciones Cancion, BindingResult validaciones, @PathVariable Long id){
        if(validaciones.hasErrors()){
            return "editarCancion";
        }
        Cancion.setId(id);
        this.servicioCanciones.actualizarCancion(Cancion);
        return "redirect:/canciones";
    }

    @DeleteMapping("/canciones/eliminar/{id}")
    public String procesarEliminarCancion(@PathVariable Long id){
        this.servicioCanciones.eliminarCancion(id);
        return "redirect:/canciones";
    }
    
}