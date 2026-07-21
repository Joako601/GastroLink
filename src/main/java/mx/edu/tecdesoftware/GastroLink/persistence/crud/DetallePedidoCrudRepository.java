package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.DetallePedido;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface DetallePedidoCrudRepository extends CrudRepository<DetallePedido, Integer> {

    List<DetallePedido> findByPedidoId(Integer pedidoId);
}