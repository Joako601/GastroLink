package mx.edu.tecdesoftware.GastroLink.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String correo;

    // Hash BCrypt de la contrasena, nunca texto plano.
    @Column(name = "contrasena", nullable = false)
    private String contrasena;

    private boolean activo;
}
