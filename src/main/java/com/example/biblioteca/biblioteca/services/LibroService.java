package com.example.biblioteca.biblioteca.services;

import com.example.biblioteca.biblioteca.model.Libro;
import com.example.biblioteca.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

public class LibroService {
    @Autowired

    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();

    }
public Libro saveLibro (Libro libro){
        return libroRepository.guardar(libro);

}
public Libro getLibroId (int id){
        return libroRepository.buscarPorId(id);


}
public Libro updateLibro (Libro libro){
        return libroRepository.actualizar(libro);

}
public String deleteLibro (int id){
       libroRepository.eliminar(id);
       return "Producto Eliminado";

}

public int totalLibros(){
        return libroRepository.totalLibros();

}

public Libro getLibroIsbn (String isbn){
    return libroRepository.buscarPorIsbn(isbn);
}
public int contarLibros (int anio){
        return  libroRepository.contarLibros(anio);

}
<<<<<<< HEAD
public Libro getAutor(String autor){
        return libroRepository.buscarPorAutor(autor);

}

public int buscarMayorAnio (){
        return libroRepository.buscarMayorAnio();
}

public int buscarMenorAnio (){
        return libroRepository.buscarmenorAnio();
}

public List<Libro> listarCronologicamente(){
        return libroRepository.listarCronologicamente();

}
}
=======

}
>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156
