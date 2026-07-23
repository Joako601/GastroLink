package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.persistence.crud.PedidoCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class PedidoRepository {

    @Autowired
    private PedidoCrudRepository pedidoCrudRepository;

    // SELECT * FROM pedidos
    public List<Pedido> getAll() {
        return (List<Pedido>) pedidoCrudRepository.findAll();
    }

    // SELECT * FROM pedidos WHERE id = ?
    public Optional<Pedido> getPedido(int pedidoId) {
        return pedidoCrudRepository.findById(pedidoId);
    }

    // SELECT * FROM pedidos WHERE id_mesa = ?
    public List<Pedido> getByMesa(Integer mesaId) {
        return pedidoCrudRepository.findByMesaId(mesaId);
    }

    // SELECT * FROM pedidos WHERE id_mesa = ? ORDER BY fecha_hora DESC
    public List<Pedido> getByMesaOrdenados(Integer mesaId) {
        return pedidoCrudRepository.findByMesaIdOrderByFechaDesc(mesaId);
    }

    // SELECT * FROM pedidos WHERE fecha_hora BETWEEN ? AND ?
    public List<Pedido> getByRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return pedidoCrudRepository.findByFechaBetween(inicio, fin);
    }

    // Guardar (insertar o actualizar) un pedido
    public Pedido save(Pedido pedido) {
        return pedidoCrudRepository.save(pedido);
    }

    // Eliminar un pedido por id
    public void delete(int pedidoId) {
        pedidoCrudRepository.deleteById(pedidoId);
    }
}