package mx.edu.tecdesoftware.GastroLink.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Integer userId;

    private String email;

    // Hash BCrypt, nunca texto plano.
    private String password;

    private boolean active;
}
