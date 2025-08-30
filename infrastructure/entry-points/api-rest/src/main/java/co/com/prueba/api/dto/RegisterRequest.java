package co.com.prueba.api.dto;


import lombok.Data;

@Data
public class RegisterRequest {
    private String nombreCompleto;
    private String email;
}
