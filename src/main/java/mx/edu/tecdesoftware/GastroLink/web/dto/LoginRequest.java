package mx.edu.tecdesoftware.GastroLink.web.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
