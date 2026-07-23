package mx.edu.tecdesoftware.GastroLink.persistence.mapper;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface DishMapper {

    @Mappings({
            @Mapping(source = "id", target = "dishId"),
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "precio", target = "price"),
            @Mapping(source = "detalle", target = "details"),
            @Mapping(source = "estado", target = "active")
    })
    Dish toDish(Platillo platillo);

    @InheritInverseConfiguration
    Platillo toPlatillo(Dish dish);
}