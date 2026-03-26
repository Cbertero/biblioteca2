package com.example.biblioteca.biblioteca.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.message.Message;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Libro {

    private int id;
    @NotBlank(message = "El ISBN es obligatorio")
    private String isbn;
    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;
    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;
    private int fechaPublicacion;
    @NotBlank(message = "El autor es obligatorio")
    private String autor;






}
