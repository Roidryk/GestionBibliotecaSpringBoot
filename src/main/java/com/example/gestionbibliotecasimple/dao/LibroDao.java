package com.example.gestionbibliotecasimple.dao;

import com.example.gestionbibliotecasimple.Models.Libro;
import com.example.gestionbibliotecasimple.Models.Usuario;

import java.util.List;

public interface LibroDao {


    List<Libro> obtenerLibros();

    void eliminar(Long id);

    void add(Libro libro);
}
