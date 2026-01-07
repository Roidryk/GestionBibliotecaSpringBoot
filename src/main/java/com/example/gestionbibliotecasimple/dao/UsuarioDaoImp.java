package com.example.gestionbibliotecasimple.dao;


import com.example.gestionbibliotecasimple.Models.Libro;
import com.example.gestionbibliotecasimple.Models.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class UsuarioDaoImp implements UsuarioDao {

    @PersistenceContext
    EntityManager em;

    @Override
    public List<Usuario> obtenerUsuarios() {

        String query = "FROM Usuario ";

        return em.createQuery(query, Usuario.class).getResultList();
    }


    @Override
    public void registrar(Usuario usuario) {
        em.merge(usuario);
    }
}
