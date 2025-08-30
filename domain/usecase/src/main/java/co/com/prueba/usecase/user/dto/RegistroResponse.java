package co.com.prueba.usecase.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegistroResponse {
    private String email;
    private String nombreCompleto;
    private String token;
}

