package mx.edu.tecdesoftware.GastroLink.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail {

    private Integer orderDetailId;

    private Integer quantity;

    private double subtotal;

    private Integer orderId;

    private Integer dishId;
}