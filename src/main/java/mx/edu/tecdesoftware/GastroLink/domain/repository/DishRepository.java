package mx.edu.tecdesoftware.GastroLink.domain.repository;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;

import java.util.List;
import java.util.Optional;

public interface DishRepository {
    List<Dish> getAll();
    Optional<Dish> getDish(int dishId);
    List<Dish> getAvailable();
    List<Dish> searchByName(String name);
    List<Dish> getAvailableUpToPrice(double price);
    Dish save(Dish dish);
    void delete(int dishId);
}