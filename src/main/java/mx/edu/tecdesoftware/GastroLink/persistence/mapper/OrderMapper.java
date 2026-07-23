package mx.edu.tecdesoftware.GastroLink.persistence.mapper;

import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mappings({
            @Mapping(source = "id", target = "orderId"),
            @Mapping(source = "fecha", target = "dateTime"),
            @Mapping(source = "mesa.id", target = "tableId")
    })
    Order toOrder(Pedido pedido);

    @InheritInverseConfiguration
    @Mapping(target = "mesa", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    Pedido toPedido(Order order);
}