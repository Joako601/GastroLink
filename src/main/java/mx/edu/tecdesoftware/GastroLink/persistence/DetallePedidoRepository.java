package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderDetailRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.DetallePedidoCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.PedidoCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.PlatilloCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.DetallePedido;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import mx.edu.tecdesoftware.GastroLink.persistence.mapper.OrderDetailMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DetallePedidoRepository implements OrderDetailRepository {

    @Autowired
    private DetallePedidoCrudRepository detallePedidoCrudRepository;
    @Autowired
    private PedidoCrudRepository pedidoCrudRepository;
    @Autowired
    private PlatilloCrudRepository platilloCrudRepository;
    @Autowired
    private OrderDetailMapper orderDetailMapper;

    // SELECT * FROM detalles_pedido
    public List<OrderDetail> getAll() {
        List<DetallePedido> detalles = (List<DetallePedido>) detallePedidoCrudRepository.findAll();
        return detalles.stream().map(orderDetailMapper::toOrderDetail).toList();
    }

    // SELECT * FROM detalles_pedido WHERE id = ?
    public Optional<OrderDetail> getDetail(int orderDetailId) {
        return detallePedidoCrudRepository.findById(orderDetailId)
                .map(orderDetailMapper::toOrderDetail);
    }

    // SELECT * FROM detalles_pedido WHERE pedido_id = ?
    public List<OrderDetail> getByOrder(Integer orderId) {
        return detallePedidoCrudRepository.findByPedidoId(orderId)
                .stream().map(orderDetailMapper::toOrderDetail).toList();
    }

    // SELECT * FROM detalles_pedido WHERE platillo_id = ?
    public List<OrderDetail> getByDish(Integer dishId) {
        return detallePedidoCrudRepository.findByPlatilloId(dishId)
                .stream().map(orderDetailMapper::toOrderDetail).toList();
    }

    // Guardar (insertar o actualizar) un detalle de pedido
    public OrderDetail save(OrderDetail orderDetail) {
        DetallePedido detallePedido = orderDetailMapper.toDetallePedido(orderDetail);

        // El mapper ignora las relaciones con pedido y platillo, asi que se
        // resuelven manualmente a partir de los ids antes de guardar.
        if (orderDetail.getOrderId() != null) {
            Pedido pedido = pedidoCrudRepository.findById(orderDetail.getOrderId()).orElse(null);
            detallePedido.setPedido(pedido);
        }
        if (orderDetail.getDishId() != null) {
            Platillo platillo = platilloCrudRepository.findById(orderDetail.getDishId()).orElse(null);
            detallePedido.setPlatillo(platillo);
        }

        return orderDetailMapper.toOrderDetail(detallePedidoCrudRepository.save(detallePedido));
    }

    // Eliminar un detalle de pedido por id
    public void delete(int orderDetailId) {
        detallePedidoCrudRepository.deleteById(orderDetailId);
    }
}