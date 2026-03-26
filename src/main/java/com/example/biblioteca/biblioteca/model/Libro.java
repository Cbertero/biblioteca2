package com.example.biblioteca.biblioteca.model;


<<<<<<< HEAD
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.message.Message;
=======
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Libro {

    private int id;
<<<<<<< HEAD
    @NotBlank(message = "El ISBN es obligatorio")
    private String isbn;
    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;
    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;
    private int fechaPublicacion;
    @NotBlank(message = "El autor es obligatorio")
=======
    private String isbn;
    private String titulo;
    private String editorial;
    private int fechaPublicacion;
>>>>>>> 763f87036b39f61f4481c7ff01f8fdb410823156
    private String autor;






}
