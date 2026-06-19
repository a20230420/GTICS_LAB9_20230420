package org.example.cliente.entity;

import jakarta.persistence.*;

import java.util.List;

public class Equipos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "area")
    private String area;

    @OneToMany(mappedBy = "equipo")
    private List<Apis> apis;

}
