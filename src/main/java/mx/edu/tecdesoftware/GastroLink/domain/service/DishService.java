package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.domain.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DishService {

    @Autowired
    private DishRepository dishRepository;

    public List<Dish> getAll() {
        return dishRepository.getAll();
    }

    public Optional<Dish> getDish(int dishId) {
        return dishRepository.getDish(dishId);
    }

    public List<Dish> getAvailable() {
        return dishRepository.getAvailable();
    }

    public List<Dish> searchByName(String name) {
        return dishRepository.searchByName(name);
    }

    public List<Dish> getAvailableUpToPrice(double price) {
        return dishRepository.getAvailableUpToPrice(price);
    }

    public Dish save(Dish dish) {
        return dishRepository.save(dish);
    }

    public boolean delete(int dishId) {
        // Verificar que existe antes de borrarlo
        if (getDish(dishId).isPresent()) {
            dishRepository.delete(dishId);
            return true;
        }

        return false;
    }
}