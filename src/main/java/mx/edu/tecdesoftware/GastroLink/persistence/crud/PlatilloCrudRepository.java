package mx.edu.tecdesoftware.GastroLink.persistence.crud;

import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PlatilloCrudRepository extends CrudRepository<Platillo, Integer> {

    // SELECT * FROM platillos WHERE estado = true
    List<Platillo> findByEstadoTrue();

    // SELECT * FROM platillos WHERE nombre ILIKE '%valor%' (sin distinguir mayusculas/minusculas)
    List<Platillo> findByNombreContainingIgnoreCase(String nombre);

    // SELECT * FROM platillos WHERE precio <= ? AND estado = true
    List<Platillo> findByPrecioLessThanEqualAndEstadoTrue(double precio);

    // SELECT EXISTS(SELECT 1 FROM platillos WHERE nombre ILIKE ? AND id <> ?)
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Integer id);

    // SELECT EXISTS(SELECT 1 FROM platillos WHERE nombre ILIKE ?)
    boolean existsByNombreIgnoreCase(String nombre);
}