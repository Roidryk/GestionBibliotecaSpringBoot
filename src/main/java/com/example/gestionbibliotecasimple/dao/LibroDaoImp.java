package com.example.gestionbibliotecasimple.dao;

import com.example.gestionbibliotecasimple.Models.Usuario;
import jakarta.persistence.PersistenceContext;


import com.example.gestionbibliotecasimple.Models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Transactional

public class LibroDaoImp implements LibroDao {
    @PersistenceContext
    EntityManager em;

    @Override
    public List<Libro> obtenerLibros() {

        String query = "FROM Libro ";

       return em.createQuery(query, Libro.class).getResultList();
    }


    @Override

    public void eliminar(Long id) {

        Libro libro = em.find(Libro.class, id);
        em.remove(libro);

    }

    @Override
    public void add(Libro libro) {
       em.merge(libro);
    }

}
