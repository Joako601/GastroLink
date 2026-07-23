package mx.edu.tecdesoftware.GastroLink.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Table {

    private Integer tableId;

    private Integer number;

    private String status;

    private Integer capacity;

    private String location;

    private boolean active;
}