package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PedidoCrudRepository extends CrudRepository<Pedido, Integer> {

    // SELECT * FROM pedidos WHERE id_mesa = ?
    List<Pedido> findByMesaId(Integer mesaId);

    // SELECT * FROM pedidos WHERE fecha_hora BETWEEN ? AND ?
    List<Pedido> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);

    // SELECT * FROM pedidos WHERE id_mesa = ? ORDER BY fecha_hora DESC
    List<Pedido> findByMesaIdOrderByFechaDesc(Integer mesaId);
}