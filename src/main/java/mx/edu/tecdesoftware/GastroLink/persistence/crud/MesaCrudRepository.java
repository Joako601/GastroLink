package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Mesa;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MesaCrudRepository extends CrudRepository<Mesa, Integer> {

    // SELECT * FROM mesas WHERE activa = true
    List<Mesa> findByActivaTrue();

    // SELECT * FROM mesas WHERE estado = ?
    List<Mesa> findByEstado(String estado);

    // SELECT * FROM mesas WHERE numero = ?
    Optional<Mesa> findByNumero(int numero);

    // SELECT * FROM mesas WHERE capacidad >= ? AND activa = true
    List<Mesa> findByCapacidadGreaterThanEqualAndActivaTrue(int capacidad);
}