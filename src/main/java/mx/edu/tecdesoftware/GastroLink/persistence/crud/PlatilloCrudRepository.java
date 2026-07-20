package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import org.springframework.data.repository.CrudRepository;

public interface PlatilloCrudRepository extends CrudRepository<Platillo, Integer> {
}