package org.example.cliente.entity;

import jakarta.persistence.*;

public class Endpoints {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ruta")
    private String ruta;

    @Column(name = "metodo_http")
    private String metodoHttp;

    @Column(name = "descripcion")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "api_id")
    private Apis api;
}
