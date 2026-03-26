package com.example.biblioteca.biblioteca.repository;

import com.example.biblioteca.biblioteca.model.Libro;
import org.springframework.stereotype.Repository;

<<<<<<< HEAD
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;
=======
import java.util.List;
import java.util.ArrayList;
>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156

@Repository

public class LibroRepository {

    private List<Libro>listaLibros = new ArrayList<>();

    public LibroRepository(){
    listaLibros.add(new Libro(1, "9789569646638", "Fuego y Sangre", "Penguin Random House Grupo Editorial", 2018, "George R. R. Martin"));
    listaLibros.add(new Libro(2, "9789563494150", "Quique Hache: El Mall Embrujado y Otras Historias", "Sm Ediciones", 2014, "Sergio Gomez"));
    listaLibros.add(new Libro(3, "9781484256251", "Spring Boot Persistence Best Practices", "Apress", 2020, "Anghel Leonard"));
    listaLibros.add(new Libro(4, "9789566075752", "Harry Potter y la piedra filosofal", "Salamandra", 2024, "J. K. Rowling"));
    listaLibros.add(new Libro(5, "9780439139601", "Harry Potter y el prisionero de Azkaban", "Scholastic", 1999, "J. K. Rowling"));
    listaLibros.add(new Libro(6, "9780439136365", "Harry Potter y el cáliz de fuego", "Scholastic", 2020, "J. K. Rowling"));
    listaLibros.add(new Libro(7, "9780321127426", "Effective Java", "AddisonWesley", 2008, "Joshua Bloch"));
    listaLibros.add(new Libro(8, "9780134685991", "Clean Architecture", "Prentice 2 ESCUELA DE ADMINISTRACIÓN Y NEGOCIOS Hall", 2017, "Robert C. Martin"));
    listaLibros.add(new Libro(9, "9780201633610", "Design Patterns", "AddisonWesley", 1994, "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"));
<<<<<<< HEAD
    listaLibros.add(new Libro(10, "9780132350884", "Clean Code", "Prentice Hall",2026, "Robert C. Martin"));
=======
    listaLibros.add(new Libro(10, "9780132350884", "Clean Code", "Prentice Hall",2020, "Robert C. Martin"));
>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156
    }

    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    public Libro buscarPorId(int id) {
        for (Libro libro : listaLibros){
            if (libro.getId() == id){
                return libro;
            }

        }

        return null;

    }

    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro: listaLibros){
                if (libro.getIsbn().equals(isbn)){
                    return libro;

                }
        }
        return null;

    }



    public Libro guardar(Libro lib) {
        listaLibros.add(lib);
        return lib;
    }

    public Libro actualizar (Libro lib){
        int id = 0;
        int idPosicion = 0;
        for (int i = 0; i < listaLibros.size();i++){
            if (listaLibros.get(i).getId() == lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }
        Libro libro1 = new Libro();
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }
    public void eliminar (int id) {
        Libro libro = buscarPorId(id);
        if (libro != null){
            listaLibros.remove(libro);
        }

    }
    public int totalLibros(){
       return listaLibros.size();}

    public int contarLibros (int anio){
        int contador = 0;
        for (Libro libro : listaLibros){
            if (libro.getFechaPublicacion()==anio){
            contador++;
        }
    }
    return contador;
}
<<<<<<< HEAD
    public Libro buscarPorAutor(String autor) {
        for (Libro libro: listaLibros){
            if (libro.getAutor().equals(autor)){
                return libro;

            }
        }
        return null;

    }

    public int buscarMayorAnio() {
        int menorAnio = listaLibros.get(0).getFechaPublicacion();
        for (Libro libro : listaLibros) {
            int anioActual = libro.getFechaPublicacion();
               if (anioActual < menorAnio) {
                    menorAnio = anioActual;
            }
        }

        return menorAnio;
    }
    public int buscarmenorAnio() {
        int mayorAnio = listaLibros.get(0).getFechaPublicacion();
        for (Libro libro : listaLibros) {
            int anioActual = libro.getFechaPublicacion();
            if (anioActual > mayorAnio) {
                mayorAnio = anioActual;
            }
        }

        return mayorAnio;
    }

    public List<Libro> listarCronologicamente() {
        return listaLibros.stream()
                .sorted(Comparator.comparingInt(Libro::getFechaPublicacion))
                .collect(Collectors.toList());
    }
=======

>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156

}
