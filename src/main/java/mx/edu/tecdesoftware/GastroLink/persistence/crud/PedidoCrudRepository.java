package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Pedido;
import org.springframework.data.repository.CrudRepository;

public interface PedidoCrudRepository extends CrudRepository<Pedido, Integer> {
}