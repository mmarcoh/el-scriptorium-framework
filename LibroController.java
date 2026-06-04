package com.elscriptorium.controller;

import com.elscriptorium.model.Libro;
import com.elscriptorium.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/libros") 
public class LibroController {

    
    @Autowired
    private LibroRepository libroRepository;

    
    @GetMapping
    public List<Libro> listarLibros() {
        
        return libroRepository.findAll();
    }

    
    @PostMapping
    public Libro guardarLibro(@RequestBody Libro libro) {
       
        return libroRepository.save(libro);
    }

    
    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable Long id) {
        // Comentario técnico: Ejecuta el DELETE en MySQL de forma ágil
        libroRepository.deleteById(id);
    }
}