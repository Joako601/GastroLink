package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.domain.User;
import mx.edu.tecdesoftware.GastroLink.domain.repository.UserRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.UsuarioCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepository implements UserRepository {

    @Autowired
    private UsuarioCrudRepository usuarioCrudRepository;
    @Autowired
    private UserMapper userMapper;

    // SELECT * FROM usuarios WHERE correo = ?
    public Optional<User> getByEmail(String email) {
        return usuarioCrudRepository.findByCorreo(email)
                .map(userMapper::toUser);
    }
}
