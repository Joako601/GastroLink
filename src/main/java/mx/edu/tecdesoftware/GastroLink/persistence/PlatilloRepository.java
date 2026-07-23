package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.persistence.crud.PlatilloCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PlatilloRepository {

    @Autowired
    private PlatilloCrudRepository platilloCrudRepository;

    // SELECT * FROM platillos
    public List<Platillo> getAll() {
        return (List<Platillo>) platilloCrudRepository.findAll();
    }

    // SELECT * FROM platillos WHERE id = ?
    public Optional<Platillo> getPlatillo(int platilloId) {
        return platilloCrudRepository.findById(platilloId);
    }

    // SELECT * FROM platillos WHERE estado = true
    public List<Platillo> getDisponibles() {
        return platilloCrudRepository.findByEstadoTrue();
    }

    // SELECT * FROM platillos WHERE nombre ILIKE '%valor%'
    public List<Platillo> buscarPorNombre(String nombre) {
        return platilloCrudRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // SELECT * FROM platillos WHERE precio <= ? AND estado = true
    public List<Platillo> getDisponiblesHastaPrecio(double precio) {
        return platilloCrudRepository.findByPrecioLessThanEqualAndEstadoTrue(precio);
    }

    // Guardar (insertar o actualizar) un platillo
    public Platillo save(Platillo platillo) {
        return platilloCrudRepository.save(platillo);
    }

    // Eliminar un platillo por id
    public void delete(int platilloId) {
        platilloCrudRepository.deleteById(platilloId);
    }
}