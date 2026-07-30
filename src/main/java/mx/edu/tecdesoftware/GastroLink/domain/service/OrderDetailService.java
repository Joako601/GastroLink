package mx.edu.tecdesoftware.GastroLink.domain.service;

import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;
import mx.edu.tecdesoftware.GastroLink.domain.repository.OrderDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderDetailService {

    @Autowired
    private OrderDetailRepository orderDetailRepository;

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
        return orderDetailRepository.save(orderDetail);
    }

    public boolean delete(int orderDetailId) {
        if (getDetail(orderDetailId).isPresent()) {
            orderDetailRepository.delete(orderDetailId);
            return true;
        }

        return false;
    }
}