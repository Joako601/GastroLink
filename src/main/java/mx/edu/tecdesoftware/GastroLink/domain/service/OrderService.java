package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> getAll() {
        return orderRepository.getAll();
    }

    public Optional<Order> getOrder(int orderId) {
        return orderRepository.getOrder(orderId);
    }

    public List<Order> getByTable(Integer tableId) {
        return orderRepository.getByTable(tableId);
    }

    public List<Order> getByTableOrdered(Integer tableId) {
        return orderRepository.getByTableOrdered(tableId);
    }

    public List<Order> getByDateRange(LocalDateTime start, LocalDateTime end) {
        return orderRepository.getByDateRange(start, end);
    }

    public Order save(Order order) {
        return orderRepository.save(order);
    }

    public boolean delete(int orderId) {
        if (getOrder(orderId).isPresent()) {
            orderRepository.delete(orderId);
            return true;
        }

        return false;
    }
}