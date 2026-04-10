package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {
    private int id;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private int idUsuario;
    private int idLibro;
}