package mx.edu.tecdesoftware.GastroLink.persistence.mapper;

import mx.edu.tecdesoftware.GastroLink.domain.User;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Usuario;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mappings({
            @Mapping(source = "id", target = "userId"),
            @Mapping(source = "correo", target = "email"),
            @Mapping(source = "contrasena", target = "password"),
            @Mapping(source = "activo", target = "active")
    })
    User toUser(Usuario usuario);

    @InheritInverseConfiguration
    Usuario toUsuario(User user);
}
