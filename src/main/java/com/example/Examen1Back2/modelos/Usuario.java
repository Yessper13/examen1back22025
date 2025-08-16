package com.example.Examen1Back2.modelos;
import com.example.Examen1Back2.ayudas.TipoUsuarios;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
//agrego tabla usuario
@Table(name = "usuario")
public class Usuario {
    @Id
    //se agrega IDENTITY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //correccion de anotacion column
    @Column (name = "id_usuario")
    private Integer id;
    //edito length
    @Column(nullable = false, length = 50)
    private String nombre;
    //correccion de anotacion column
    @Column (name = "correo_electronico", unique = true, length = 50)
    private String correoElectronico;
    //agrego la columna password
    @Column (name = "password", unique = false, nullable = false, length = 10)
    private String contraseña;
    //agrego columna de telefono
    @Column (name = "Telefono", unique = false, nullable = false, length = 10)
    private String telefono;
    @Enumerated(EnumType.STRING)
    //se hace llamado al enum que cree con los tipos de usuario, estudiante, profesor
    private TipoUsuarios tipoUsuario;

    //Estableciendo la relacion uno a uno con la tabla docente
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "docente-usuario")
    private Docente docente;

    public Usuario() {
    }

    public Usuario(Integer id, String nombre, String correoElectronico, String contraseña, String telefono, TipoUsuarios tipoUsuario, Docente docente) {
        this.id = id;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contraseña = contraseña;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
        this.docente = docente;
    }
}