package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.Dish;
import mx.edu.tecdesoftware.GastroLink.domain.Order;
import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;
import mx.edu.tecdesoftware.GastroLink.domain.repository.DishRepository;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderDetailRepository;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class OrderDetailService {

    @Autowired
    private OrderDetailRepository orderDetailRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private DishRepository dishRepository;

    public List<OrderDetail> getAll() {
        return orderDetailRepository.getAll();
    }

    public Optional<OrderDetail> getDetail(int orderDetailId) {
        return orderDetailRepository.getDetail(orderDetailId);
    }

    public List<OrderDetail> getByOrder(Integer orderId) {
        return orderDetailRepository.getByOrder(orderId);
    }

    public List<OrderDetail> getByDish(Integer dishId) {
        return orderDetailRepository.getByDish(dishId);
    }

    public OrderDetail save(OrderDetail orderDetail) {
        if (orderDetail.getQuantity() == null || orderDetail.getQuantity() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }
        if (orderDetail.getOrderId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "orderId is required");
        }
        if (orderDetail.getDishId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "dishId is required");
        }

        Order order = orderRepository.getOrder(orderDetail.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order " + orderDetail.getOrderId() + " does not exist"));

        Dish dish = dishRepository.getDish(orderDetail.getDishId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Dish " + orderDetail.getDishId() + " does not exist"));

        if (!dish.isActive()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Dish '" + dish.getName() + "' is not active and cannot be ordered");
        }

        // El subtotal siempre se calcula a partir del precio real del platillo
        orderDetail.setSubtotal(dish.getPrice() * orderDetail.getQuantity());

        OrderDetail saved = orderDetailRepository.save(orderDetail);
        recalculateOrderTotal(order.getOrderId());
        return saved;
    }

    public boolean delete(int orderDetailId) {
        Optional<OrderDetail> detail = getDetail(orderDetailId);
        if (detail.isPresent()) {
            orderDetailRepository.delete(orderDetailId);
            if (detail.get().getOrderId() != null) {
                recalculateOrderTotal(detail.get().getOrderId());
            }
            return true;
        }

        return false;
    }

    // Mantiene Order.total sincronizado con la suma real de sus detalles.
    private void recalculateOrderTotal(Integer orderId) {
        double total = orderDetailRepository.getByOrder(orderId)
                .stream()
                .mapToDouble(OrderDetail::getSubtotal)
                .sum();

        orderRepository.getOrder(orderId).ifPresent(order -> {
            order.setTotal(total);
            orderRepository.save(order);
        });
    }
}