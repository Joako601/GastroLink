package mx.edu.tecdesoftware.GastroLink.domain.repository;

import mx.edu.tecdesoftware.GastroLink.domain.Order;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    List<Order> getAll();
    Optional<Order> getOrder(int orderId);
    List<Order> getByTable(Integer tableId);
    List<Order> getByTableOrdered(Integer tableId);
    List<Order> getByDateRange(LocalDateTime start, LocalDateTime end);
    Order save(Order order);
    void delete(int orderId);
}