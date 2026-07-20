package mx.edu.tecdesoftware.GastroLink.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "mesas")
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private int numero;

    private String estado;

    private int capacidad;

    private String ubicacion;

    private boolean activa;
}