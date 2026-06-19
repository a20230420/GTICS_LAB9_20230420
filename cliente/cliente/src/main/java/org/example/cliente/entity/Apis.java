package org.example.cliente.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

public class Apis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "version")
    private String version;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @Column(name = "estado")
    private String estado;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipos equipo;

    @OneToMany(mappedBy = "api", cascade = CascadeType.ALL)
    private List<Endpoints> endpoints;

}
