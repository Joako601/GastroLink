package mx.edu.tecdesoftware.GastroLink.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dish {

    private Integer dishId;

    private String name;

    private double price;

    private String details;

    private boolean active;
}