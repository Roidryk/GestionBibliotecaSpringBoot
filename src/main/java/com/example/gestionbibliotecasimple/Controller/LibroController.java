package com.example.gestionbibliotecasimple.Controller;

import com.example.gestionbibliotecasimple.Models.Libro;
import com.example.gestionbibliotecasimple.Models.Usuario;
import com.example.gestionbibliotecasimple.dao.LibroDao;
import com.example.gestionbibliotecasimple.dao.UsuarioDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/biblioteca")
public class LibroController {

    @Autowired
    private LibroDao libroDao;



   @RequestMapping("")
    public static void Inicio(){
        System.out.println("Biblioteca Iniciado");


    }

    @GetMapping("/{id}")
    public Libro getLibro(@PathVariable Long id){

        Libro libro = new Libro();
        libro.setId(id);
        libro.setTitulo("Biblioteca");
        libro.setAutor("Biblio");
        libro.setAnio("2018");
        libro.setDisponible(true);

        return libro;
    }



   @GetMapping("/editar")
    public Libro editar(){

        Libro libro = new Libro();
        libro.setId(234L);
        libro.setTitulo("Biblioteca");
        libro.setAutor("Biblio");
        libro.setAnio("2018");
        libro.setDisponible(true);

        return libro;
    }


    @DeleteMapping("/lista/{id}")
    public void eliminar(@PathVariable Long id){

     libroDao.eliminar(id);

    }

    @GetMapping("/buscar")
    public Libro buscar (){

        Libro libro = new Libro();
        libro.setId(234L);
        libro.setTitulo("Biblioteca");
        libro.setAutor("Biblio");
        libro.setAnio("2018");
        libro.setDisponible(true);

        return libro;
    }
    @GetMapping("/lista")
    public List<Libro> getLista() {

        return libroDao.obtenerLibros();
    }

    @PostMapping("/add")
    public void addLibro(@RequestBody Libro libro ) {
        libroDao.add(libro);
    }



}
