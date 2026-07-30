package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.domain.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
        if (dish.getName() == null || dish.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dish name is required");
        }
        if (dish.getPrice() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dish price cannot be negative");
        }
        if (dishRepository.existsByName(dish.getName().trim(), dish.getDishId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A dish named '" + dish.getName() + "' already exists");
        }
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