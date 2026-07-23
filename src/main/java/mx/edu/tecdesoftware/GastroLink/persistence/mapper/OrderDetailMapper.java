package mx.edu.tecdesoftware.GastroLink.persistence.mapper;

import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.DetallePedido;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface OrderDetailMapper {

    @Mappings({
            @Mapping(source = "id", target = "orderDetailId"),
            @Mapping(source = "cantidad", target = "quantity"),
            @Mapping(source = "pedido.id", target = "orderId"),
            @Mapping(source = "platillo.id", target = "dishId")
    })
    OrderDetail toOrderDetail(DetallePedido detallePedido);

    @InheritInverseConfiguration
    @Mapping(target = "pedido", ignore = true)
    @Mapping(target = "platillo", ignore = true)
    DetallePedido toDetallePedido(OrderDetail orderDetail);
}