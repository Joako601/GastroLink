package mx.edu.tecdesoftware.GastroLink.persistence;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.domain.repository.DishRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.crud.PlatilloCrudRepository;
import mx.edu.tecdesoftware.GastroLink.persistence.entity.Platillo;
import mx.edu.tecdesoftware.GastroLink.persistence.mapper.DishMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PlatilloRepository implements DishRepository {

    @Autowired
    private PlatilloCrudRepository platilloCrudRepository;
    @Autowired
    private DishMapper dishMapper;

    // SELECT * FROM platillos
    public List<Dish> getAll() {
        List<Platillo> platillos = (List<Platillo>) platilloCrudRepository.findAll();
        return platillos.stream().map(dishMapper::toDish).toList();
    }

    // SELECT * FROM platillos WHERE id = ?
    public Optional<Dish> getDish(int dishId) {
        return platilloCrudRepository.findById(dishId)
                .map(dishMapper::toDish);
    }

    // SELECT * FROM platillos WHERE estado = true
    public List<Dish> getAvailable() {
        return platilloCrudRepository.findByEstadoTrue()
                .stream().map(dishMapper::toDish).toList();
    }

    // SELECT * FROM platillos WHERE nombre ILIKE '%valor%'
    public List<Dish> searchByName(String name) {
        return platilloCrudRepository.findByNombreContainingIgnoreCase(name)
                .stream().map(dishMapper::toDish).toList();
    }

    // SELECT * FROM platillos WHERE precio <= ? AND estado = true
    public List<Dish> getAvailableUpToPrice(double price) {
        return platilloCrudRepository.findByPrecioLessThanEqualAndEstadoTrue(price)
                .stream().map(dishMapper::toDish).toList();
    }

    // SELECT EXISTS(SELECT 1 FROM platillos WHERE nombre ILIKE ? [AND id <> ?])
    public boolean existsByName(String name, Integer excludeDishId) {
        if (excludeDishId == null) {
            return platilloCrudRepository.existsByNombreIgnoreCase(name);
        }
        return platilloCrudRepository.existsByNombreIgnoreCaseAndIdNot(name, excludeDishId);
    }

    // Guardar (insertar o actualizar) un platillo
    public Dish save(Dish dish) {
        Platillo platillo = dishMapper.toPlatillo(dish);
        return dishMapper.toDish(platilloCrudRepository.save(platillo));
    }

    // Eliminar un platillo por id
    public void delete(int dishId) {
        platilloCrudRepository.deleteById(dishId);
    }
}