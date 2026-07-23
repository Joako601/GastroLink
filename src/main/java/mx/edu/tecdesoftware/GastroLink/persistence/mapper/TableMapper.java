package mx.edu.tecdesoftware.GastroLink.persistence.mapper;

import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Mesa;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface TableMapper {

    @Mappings({
            @Mapping(source = "id", target = "tableId"),
            @Mapping(source = "numero", target = "number"),
            @Mapping(source = "estado", target = "status"),
            @Mapping(source = "capacidad", target = "capacity"),
            @Mapping(source = "ubicacion", target = "location"),
            @Mapping(source = "activa", target = "active")
    })
    Table toTable(Mesa mesa);

    @InheritInverseConfiguration
    Mesa toMesa(Table table);
}