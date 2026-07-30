package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.domain.Table;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderRepository;
import mx.edu.tecdesoftware.GastroLink.domain.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private TableRepository tableRepository;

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
        if (order.getTableId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tableId is required");
        }

        Table table = tableRepository.getTable(order.getTableId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Table " + order.getTableId() + " does not exist"));

        if (!table.isActive()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Table " + table.getNumber() + " is not active");
        }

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