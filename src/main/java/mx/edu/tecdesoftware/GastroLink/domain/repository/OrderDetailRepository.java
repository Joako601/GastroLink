package mx.edu.tecdesoftware.GastroLink.domain.repository;

import mx.edu.tecdesoftware.GastroLink.domain.OrderDetail;

import java.util.List;
import java.util.Optional;

public interface OrderDetailRepository {
    List<OrderDetail> getAll();
    Optional<OrderDetail> getDetail(int orderDetailId);
    List<OrderDetail> getByOrder(Integer orderId);
    List<OrderDetail> getByDish(Integer dishId);
    OrderDetail save(OrderDetail orderDetail);
    void delete(int orderDetailId);
}