package com.example.gestionbibliotecasimple.Models;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "libros")
@ToString @EqualsAndHashCode
public class Libro {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Getter @Setter @Column(name = "id")
    private Long  id;

    @Getter @Setter @Column(name = "titulo")
    private String titulo;

    @Getter @Setter @Column(name = "autor")
    private String autor;

    @Getter @Setter @Column(name = "fecha")
    private String anio;

    @Getter @Setter @Column(name = "disponible")
    private boolean disponible;


}
