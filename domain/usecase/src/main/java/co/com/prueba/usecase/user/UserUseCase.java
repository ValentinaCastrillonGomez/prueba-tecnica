package co.com.prueba.usecase.user;

import co.com.prueba.model.generator.gateways.EnvioRepository;
import co.com.prueba.model.generator.gateways.GeneradorRepository;
import co.com.prueba.model.token.Token;
import co.com.prueba.model.token.gateways.TokenRepository;
import co.com.prueba.model.user.User;
import co.com.prueba.model.user.gateways.UserRepository;
import co.com.prueba.usecase.user.dto.RegistroResponse;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final EnvioRepository envioRepository;
    private final GeneradorRepository generadorRepository;

    public RegistroResponse registrarUsuario(String nombreCompleto, String email) {
        User user = User.builder().name(nombreCompleto).email(email).status(false).build();
        userRepository.save(user);
        Token token = createToken(email);
        envioRepository.enviar(token, "user/active?token="+token.getToken());
        return new RegistroResponse(email, nombreCompleto, "Usuario registrado. Por favor, verifica tu correo para activar la cuenta.");
    }

    public void activarUsuario(String tokenStr) {
        Token token = tokenRepository.findByToken(tokenStr).orElseThrow(() -> new RuntimeException("Token inválido"));
        if (token.isUses() || token.getExpiration().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expirado o ya usado");
        }
        User user = userRepository.findByEmail(token.getEmail()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        user.setStatus(true);
        user.setPassword(UUID.randomUUID().toString());

        userRepository.save(user);
        token.setUses(true);
        tokenRepository.save(token);
    }


    public String autenticarYGenerarToken(String email, String password) {
        return userRepository.findByEmail(email).filter(User::isStatus)
                .filter(user -> user.getPassword().equals(password))
                .map(generadorRepository::generar).orElseThrow(() -> new RuntimeException("Credenciales inválidas o usuario inactivo"));
    }


    public void solicitarRecuperacion(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Token token = createToken(user.getEmail());
        envioRepository.enviar(token, "user/reset?token="+token.getToken());
    }


    public void recuperarPassword(String tokenStr, String nuevaPassword) {
        Token token = tokenRepository.findByToken(tokenStr).orElseThrow(() -> new RuntimeException("Token inválido"));
        if (token.isUses() || token.getExpiration().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expirado o ya usado");
        }
        User user = userRepository.findByEmail(token.getEmail()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        user.setPassword(nuevaPassword);

        userRepository.save(user);
        token.setUses(true);
        tokenRepository.save(token);
    }


    private Token createToken(String email) {
        String jwt = UUID.randomUUID().toString();
        Token token = Token.builder().token(jwt).email(email).uses(false).expiration(LocalDateTime.now().plusHours(24)).build();
        tokenRepository.save(token);
        return token;
    }


}
