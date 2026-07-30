package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.MesaCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.PedidoCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Mesa;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import mx.edu.tecdesoftware.GastroLink.persistence.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class PedidoRepository implements OrderRepository {

    @Autowired
    private PedidoCrudRepository pedidoCrudRepository;
    @Autowired
    private MesaCrudRepository mesaCrudRepository;
    @Autowired
    private OrderMapper orderMapper;

    // SELECT * FROM pedidos
    public List<Order> getAll() {
        List<Pedido> pedidos = (List<Pedido>) pedidoCrudRepository.findAll();
        return pedidos.stream().map(orderMapper::toOrder).toList();
    }

    // SELECT * FROM pedidos WHERE id = ?
    public Optional<Order> getOrder(int orderId) {
        return pedidoCrudRepository.findById(orderId)
                .map(orderMapper::toOrder);
    }

    // SELECT * FROM pedidos WHERE id_mesa = ?
    public List<Order> getByTable(Integer tableId) {
        return pedidoCrudRepository.findByMesaId(tableId)
                .stream().map(orderMapper::toOrder).toList();
    }

    // SELECT * FROM pedidos WHERE id_mesa = ? ORDER BY fecha_hora DESC
    public List<Order> getByTableOrdered(Integer tableId) {
        return pedidoCrudRepository.findByMesaIdOrderByFechaDesc(tableId)
                .stream().map(orderMapper::toOrder).toList();
    }

    // SELECT * FROM pedidos WHERE fecha_hora BETWEEN ? AND ?
    public List<Order> getByDateRange(LocalDateTime start, LocalDateTime end) {
        return pedidoCrudRepository.findByFechaBetween(start, end)
                .stream().map(orderMapper::toOrder).toList();
    }

    // Guardar (insertar o actualizar) un pedido
    public Order save(Order order) {
        Pedido pedido = orderMapper.toPedido(order);

        // El mapper ignora la relacion con mesa, asi que se resuelve manualmente
        // a partir del tableId antes de delegar el guardado.
        if (order.getTableId() != null) {
            Mesa mesa = mesaCrudRepository.findById(order.getTableId()).orElse(null);
            pedido.setMesa(mesa);
        }

        return orderMapper.toOrder(pedidoCrudRepository.save(pedido));
    }

    // Eliminar un pedido por id
    public void delete(int orderId) {
        pedidoCrudRepository.deleteById(orderId);
    }
}