package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UsuarioCrudRepository extends CrudRepository<Usuario, Integer> {

    // SELECT * FROM usuarios WHERE correo = ?
    Optional<Usuario> findByCorreo(String correo);
}
