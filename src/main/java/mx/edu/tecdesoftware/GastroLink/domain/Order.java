package mx.edu.tecdesoftware.GastroLink.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private Integer orderId;

    private LocalDateTime dateTime;

    private double total;

    private Integer tableId;
}