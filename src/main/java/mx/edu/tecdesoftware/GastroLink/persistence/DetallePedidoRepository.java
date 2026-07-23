package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.persistence.crud.DetallePedidoCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.DetallePedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DetallePedidoRepository {

    @Autowired
    private DetallePedidoCrudRepository detallePedidoCrudRepository;

    // SELECT * FROM detalles_pedido
    public List<DetallePedido> getAll() {
        return (List<DetallePedido>) detallePedidoCrudRepository.findAll();
    }

    // SELECT * FROM detalles_pedido WHERE id = ?
    public Optional<DetallePedido> getDetalle(int detalleId) {
        return detallePedidoCrudRepository.findById(detalleId);
    }

    // SELECT * FROM detalles_pedido WHERE pedido_id = ?
    public List<DetallePedido> getByPedido(Integer pedidoId) {
        return detallePedidoCrudRepository.findByPedidoId(pedidoId);
    }

    // SELECT * FROM detalles_pedido WHERE platillo_id = ?
    public List<DetallePedido> getByPlatillo(Integer platilloId) {
        return detallePedidoCrudRepository.findByPlatilloId(platilloId);
    }

    // Guardar (insertar o actualizar) un detalle de pedido
    public DetallePedido save(DetallePedido detallePedido) {
        return detallePedidoCrudRepository.save(detallePedido);
    }

    // Eliminar un detalle de pedido por id
    public void delete(int detalleId) {
        detallePedidoCrudRepository.deleteById(detalleId);
    }
}