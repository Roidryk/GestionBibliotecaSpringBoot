package com.example.gestionbibliotecasimple.Controller;

import com.example.gestionbibliotecasimple.Models.Libro;
import com.example.gestionbibliotecasimple.Models.Usuario;
import com.example.gestionbibliotecasimple.dao.UsuarioDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class UsuarioController {

    @Autowired
    private UsuarioDao usuarioDao;

    @GetMapping("/usuario")
    public List<Usuario> getUsuarios() {

            return usuarioDao.obtenerUsuarios();
    }

    @PostMapping("/usuarios")
    public void registrarUsuario(@RequestBody Usuario usuario) {
        usuarioDao.registrar(usuario);
    }
}
