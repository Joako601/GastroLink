package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PedidoCrudRepository extends CrudRepository<Pedido, Integer> {

    List<Pedido> findByMesaId(Integer mesaId);

}