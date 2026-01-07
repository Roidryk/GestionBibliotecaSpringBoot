package com.example.gestionbibliotecasimple.Models;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "usuarios")
@ToString @EqualsAndHashCode
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter @Setter @Column(name = "id")
    private Long id;

    @Getter @Setter @Column(name = "nombre")
  private String  nombre;

    @Getter @Setter @Column(name = "email")
  private String email;

    @Getter @Setter @Column(name = "password")
  private String password;

}
