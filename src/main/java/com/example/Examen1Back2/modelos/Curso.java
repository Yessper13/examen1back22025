package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
//agrego anotacion @Table
//agrego tabla curso
@Table(name = "curso")
public class Curso {
//se agregan las anotaciones @Id,@GeneratedValue
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //agrego columna de nombre
    @Column(nullable = false, length = 50)
    //agrego ;
    private String nombre;
    @ManyToOne
    //retiro ; en el @JoinColumn
    @JoinColumn(name="fk_docente", referencedColumnName = "id")
    @JsonBackReference(value = "docente-curso")
    //se agrega ; faltante
    Docente docente;

    public Curso() {
    }

    public Curso(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
    //se agregan geters y seters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}
