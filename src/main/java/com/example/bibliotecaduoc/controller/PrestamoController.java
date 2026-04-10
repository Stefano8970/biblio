package com.example.bibliotecaduoc.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.example.bibliotecaduoc.model.Prestamo;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
public class PrestamoController {

    private List<Prestamo> listaPrestamos = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Prestamo>> listarPrestamos() {
        return new ResponseEntity<>(listaPrestamos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Prestamo> guardarPrestamo(@RequestBody Prestamo nuevoPrestamo) {
        listaPrestamos.add(nuevoPrestamo);
        return new ResponseEntity<>(nuevoPrestamo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> obtenerPrestamo(@PathVariable int id) {
        for (Prestamo p : listaPrestamos) {
            if (p.getId() == id) {
                return new ResponseEntity<>(p, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prestamo> actualizarPrestamo(@PathVariable int id, @RequestBody Prestamo prestamoEditado) {
        for (int i = 0; i < listaPrestamos.size(); i++) {
            if (listaPrestamos.get(i).getId() == id) {
                listaPrestamos.set(i, prestamoEditado);
                return new ResponseEntity<>(prestamoEditado, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPrestamo(@PathVariable int id) {
        boolean eliminado = listaPrestamos.removeIf(p -> p.getId() == id);
        if (eliminado) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
