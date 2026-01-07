package com.example.gestionbibliotecasimple.dao;

import com.example.gestionbibliotecasimple.Models.Libro;
import com.example.gestionbibliotecasimple.Models.Usuario;

import java.util.List;

public interface UsuarioDao {

    List<Usuario> obtenerUsuarios();

     void registrar(Usuario usuario);
}
