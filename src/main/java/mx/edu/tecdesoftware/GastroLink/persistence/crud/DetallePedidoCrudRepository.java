package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.DetallePedido;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface DetallePedidoCrudRepository extends CrudRepository<DetallePedido, Integer> {

    // SELECT * FROM detalles_pedido WHERE pedido_id = ?
    List<DetallePedido> findByPedidoId(Integer pedidoId);

    // SELECT * FROM detalles_pedido WHERE platillo_id = ?
    List<DetallePedido> findByPlatilloId(Integer platilloId);
}