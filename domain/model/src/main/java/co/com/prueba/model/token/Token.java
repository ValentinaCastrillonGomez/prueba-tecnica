package co.com.prueba.model.token;

import lombok.AllArgsConstructor;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Token {
    private Long id;
    private String token;
    private String email;
    private boolean uses;
    private LocalDateTime expiration;
}
