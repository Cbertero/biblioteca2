package com.example.biblioteca.biblioteca.controller;


import com.example.biblioteca.biblioteca.model.Libro;
import com.example.biblioteca.biblioteca.services.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping ("/api/v1/libros")
public class LibroController {
@Autowired
    private LibroService libroService;
@GetMapping
    public List<Libro> listarLibro (){
    return libroService.getLibros();
 }
@PostMapping
public ResponseEntity<Libro> agregarLibro(@Valid @RequestBody Libro libro) {
    Libro nuevoLibro = libroService.saveLibro(libro);
    return ResponseEntity.status(HttpStatus.CREATED).body(nuevoLibro);
}
@GetMapping ("/id/{id}")
    public Libro buscarLibro (@PathVariable int id){
    return libroService.getLibroId(id);

}
@PutMapping("{id}")
    public Libro actualizarLibro (@RequestBody Libro libro, @PathVariable int id){
    return libroService.updateLibro(libro);

}
@DeleteMapping("{id}")
    public String eliminarLibro (@PathVariable int id){
    return libroService.deleteLibro(id);
}

@GetMapping ("/total")
    public int totalLibro (){
    return libroService.totalLibros();
}

@GetMapping ("/isbn/{isbn}")
    public Libro  buscarLibroIsbn (@PathVariable String isbn){
        return libroService.getLibroIsbn(isbn);
}
@GetMapping ("/conteo/{fechaPublicacion}")
    public int contarLibrosPorAnios (@PathVariable int fechaPublicacion){
    int total = libroService.contarLibros(fechaPublicacion);
    return total;
}

@GetMapping ("/autor/{autor}")
    public Libro buscarAutor (@PathVariable String autor){
    return libroService.getAutor(autor);
}

@GetMapping ("/mayor")
    public int buscarMayorAnio() {
        int mayorAnio = libroService.buscarMayorAnio();
        return mayorAnio;
    }
    @GetMapping ("/menor")
    public int buscarMenorAnio() {
        int menorAnio = libroService.buscarMenorAnio();
        return menorAnio;


}

@GetMapping ("/listar")
    public List<Libro> listarLibros (){
    return libroService.listarCronologicamente();
}
}
